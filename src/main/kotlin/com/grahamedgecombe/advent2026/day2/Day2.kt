package com.grahamedgecombe.advent2026.day2

import com.grahamedgecombe.advent2026.Puzzle
import com.grahamedgecombe.advent2026.UnsolvableException

object Day2 : Puzzle<String>(2) {
    private const val PATTERN = "roygbv"

    override fun parse(input: Sequence<String>): String {
        return input.single()
    }

    override fun solvePart1(input: String): Int {
        var position = 0
        var distance = 0

        for (char in input) {
            val next = findNext(position, char)
            distance += next - position
            position = next
        }

        return distance
    }

    override fun solvePart2(input: String): Int {
        val freq = input.groupingBy { it }.eachCountTo(mutableMapOf())

        var position = 0
        var distance = 0

        while (true) {
            var bestChar: Char? = null
            var bestPosition = position

            for (char in freq.keys) {
                val next = findNext(position, char)
                if (next > bestPosition) {
                    bestChar = char
                    bestPosition = next
                }
            }

            if (bestChar == null) {
                break
            }

            distance += bestPosition - position
            position = bestPosition

            val remaining = freq[bestChar]!!
            if (remaining <= 1) {
                freq.remove(bestChar)
            } else {
                freq[bestChar] = remaining - 1
            }
        }

        return distance
    }

    private fun findNext(position: Int, char: Char): Int {
        var position = position

        for (i in 0 until PATTERN.length) {
            position++

            if (PATTERN[position % PATTERN.length] == char) {
                return position
            }
        }

        throw UnsolvableException()
    }
}
