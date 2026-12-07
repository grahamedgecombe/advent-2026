package com.grahamedgecombe.advent2026.day7

import com.grahamedgecombe.advent2026.Puzzle
import com.grahamedgecombe.advent2026.UnsolvableException
import com.grahamedgecombe.advent2026.util.Vector2

object Day7 : Puzzle<Map<String, Location>>(7) {
    override fun parse(input: Sequence<String>): Map<String, Location> {
        return buildMap {
            for (line in input) {
                val parts = line.split(" is ", limit = 2)

                val key = parts[0]
                val value = Location.parse(parts[1])

                put(key, value)
            }
        }
    }

    override fun solvePart1(input: Map<String, Location>): String {
        val v = locate(input, "SHOVEL")
        return "${v.x},${v.y}"
    }

    private fun locate(locations: Map<String, Location>, key: String): Vector2 {
        val location = locations[key] ?: throw UnsolvableException()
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
}
