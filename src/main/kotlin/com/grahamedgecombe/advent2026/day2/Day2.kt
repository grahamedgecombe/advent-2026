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
