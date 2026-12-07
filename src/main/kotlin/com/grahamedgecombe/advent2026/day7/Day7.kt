package com.grahamedgecombe.advent2026.day7

import com.google.common.collect.HashMultimap
import com.google.common.collect.SetMultimap
import com.grahamedgecombe.advent2026.Puzzle
import com.grahamedgecombe.advent2026.UnsolvableException
import com.grahamedgecombe.advent2026.util.Vector2
import com.microsoft.z3.Context
import com.microsoft.z3.IntExpr
import com.microsoft.z3.Status

object Day7 : Puzzle<SetMultimap<String, Location>>(7) {
    override fun parse(input: Sequence<String>): SetMultimap<String, Location> {
        val map = HashMultimap.create<String, Location>()

        for (line in input) {
            val parts = line.split(" is ", limit = 2)

            val key = parts[0]
            val value = Location.parse(parts[1])

            map.put(key, value)
        }

        return map
    }

    override fun solvePart1(input: SetMultimap<String, Location>): String {
        val v = locate(input, "SHOVEL")
        return "${v.x},${v.y}"
    }

    override fun solvePart2(input: SetMultimap<String, Location>): String {
        Context().use { ctx ->
            val solver = ctx.mkSolver()
            val variables = mutableMapOf<String, Pair<IntExpr, IntExpr>>()

            for ((key, location) in input.entries()) {
                val (x, y) = getVariable(ctx, variables, key)

                when (location) {
                    is Location.Absolute -> {
                        solver.add(ctx.mkEq(x, ctx.mkInt(location.v.x)))
                        solver.add(ctx.mkEq(y, ctx.mkInt(location.v.y)))
                    }
                    is Location.Relative -> {
                        val (originX, originY) = getVariable(ctx, variables, location.origin)
                        solver.add(ctx.mkEq(x, ctx.mkAdd(originX, ctx.mkInt(location.v.x))))
                        solver.add(ctx.mkEq(y, ctx.mkAdd(originY, ctx.mkInt(location.v.y))))
                    }
                    is Location.Between -> {
                        val (ax, ay) = getVariable(ctx, variables, location.a)
                        val (bx, by) = getVariable(ctx, variables, location.b)
                        solver.add(ctx.mkEq(ctx.mkMul(ctx.mkInt(2), x), ctx.mkAdd(ax, bx)))
                        solver.add(ctx.mkEq(ctx.mkMul(ctx.mkInt(2), y), ctx.mkAdd(ay, by)))
                    }
                }
            }

            if (solver.check() != Status.SATISFIABLE) {
                throw UnsolvableException()
            }

            val (x, y) = variables["X"] ?: throw UnsolvableException()
            return "${solver.model.eval(x, false)},${solver.model.eval(y, false)}"
        }
    }

    private fun locate(locations: SetMultimap<String, Location>, key: String): Vector2 {
        val location = locations[key].firstOrNull() ?: throw UnsolvableException()
        return when (location) {
            is Location.Absolute -> location.v
            is Location.Relative -> {
                val origin = locate(locations, location.origin)
                origin + location.v
            }
            is Location.Between -> {
                val a = locate(locations, location.a)
                val b = locate(locations, location.b)
                Vector2((a.x + b.x) / 2, (a.y + b.y) / 2)
            }
        }
    }

    private fun getVariable(ctx: Context, variables: MutableMap<String, Pair<IntExpr, IntExpr>>, key: String): Pair<IntExpr, IntExpr> {
        return variables.computeIfAbsent(key) {
            val x = ctx.mkIntConst("x_$key")
            val y = ctx.mkIntConst("y_$key")
            Pair(x, y)
        }
    }
}
