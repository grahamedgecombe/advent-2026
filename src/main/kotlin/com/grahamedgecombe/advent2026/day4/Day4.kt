package com.grahamedgecombe.advent2026.day4

import com.grahamedgecombe.advent2026.Puzzle

object Day4 : Puzzle<List<String>>(4) {
    override fun parse(input: Sequence<String>): List<String> {
        return input.toList()
    }

    override fun solvePart1(input: List<String>): Int {
        return input.sumOf { barcode ->
            minLength(barcode)
        }
    }

    override fun solvePart2(input: List<String>): Int {
        return minLength(input.joinToString(""))
    }

    private fun minLength(barcode: String): Int {
        for (len in 1 until barcode.length) {
            if (isValid(barcode, len)) {
                return len
            }
        }

        return barcode.length
    }

    private fun isValid(barcode: String, len: Int): Boolean {
        val alphabet = mutableSetOf<Char>()

        for (i in 0 until len) {
            alphabet.clear()

            for ((j, c) in barcode.withIndex()) {
                if (i == j % len && c != '?') {
                    alphabet += c

                    if (alphabet.size > 1) {
                        return false
                    }
                }
            }
        }

        return true
    }
}
