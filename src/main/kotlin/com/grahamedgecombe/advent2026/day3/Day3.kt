package com.grahamedgecombe.advent2026.day3

import com.grahamedgecombe.advent2026.Puzzle
import com.grahamedgecombe.advent2026.util.CharGrid

object Day3 : Puzzle<CharGrid>(3) {
    override fun parse(input: Sequence<String>): CharGrid {
        return CharGrid.parse(input.toList(), '.')
    }

    override fun solvePart1(input: CharGrid): Int {
        var squares = 0

        for (x0 in 0 until input.width) {
            for (y0 in 0 until input.height) {
                if (input[x0, y0] != '#') {
                    continue
                }

                for (sideLen in 1 until minOf(input.width - x0, input.height - y0)) {
                    val x1 = x0 + sideLen
                    val y1 = y0 + sideLen

                    if (input[x0, y1] == '#' && input[x1, y0] == '#' && input[x1, y1] == '#') {
                        squares++
                    }
                }
            }
        }

        return squares
    }
}
