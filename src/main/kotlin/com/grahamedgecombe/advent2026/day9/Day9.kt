package com.grahamedgecombe.advent2026.day9

import com.grahamedgecombe.advent2026.Puzzle
import com.grahamedgecombe.advent2026.util.CharGrid
import java.util.Collections

object Day9 : Puzzle<CharGrid>(9) {
    private val SIDES = mapOf(
        '|' to setOf(Side.Top, Side.Bottom),
        '-' to setOf(Side.Left, Side.Right),
        'F' to setOf(Side.Bottom, Side.Right),
        '7' to setOf(Side.Bottom, Side.Left),
        'L' to setOf(Side.Top, Side.Right),
        'J' to setOf(Side.Top, Side.Left),
    )
    private val WEIGHTS = mapOf(
        '|' to 2,
        '-' to 3,
        'F' to 5,
        '7' to 7,
        'L' to 11,
        'J' to 13,
    )

    override fun parse(input: Sequence<String>): CharGrid {
        return CharGrid.parse(input.toList(), default = '#')
    }

    override fun solvePart1(input: CharGrid): Long {
        val connected = mutableSetOf<Side>()
        val disconnected = mutableSetOf<Side>()
        var changed: Boolean
        do {
            changed = false

            for ((v, tile) in input) {
                if (tile != '.') {
                    continue
                }

                connected.clear()
                disconnected.clear()

                for (side in Side.entries) {
                    val neighbour = input[v + side.vector]
                    if (neighbour == '.') {
                        continue
                    }

                    if (side.opposite in SIDES.getOrDefault(neighbour, emptySet())) {
                        connected += side
                    } else {
                        disconnected += side
                    }
                }

                val candidate = SIDES.filterValues {
                    it.containsAll(connected) && Collections.disjoint(it, disconnected)
                }.map { it.key }.singleOrNull()
                if (candidate != null) {
                    input[v] = candidate
                    changed = true
                }
            }
        } while (changed)

        return input.sumOf { (v, tile) ->
            WEIGHTS.getOrDefault(tile, 0).toLong() * (v.x * 1000 + v.y + 1)
        }
    }
}
