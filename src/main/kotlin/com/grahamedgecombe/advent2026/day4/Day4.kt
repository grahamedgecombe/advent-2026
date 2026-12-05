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

    private fun matches(barcode: String, instructions: String): Boolean {
        if (instructions.isEmpty() || instructions.length > barcode.length) {
            return false
        }

        for ((i, c) in barcode.withIndex()) {
            if (c == '?') {
                continue
            }

            if (c != instructions[i % instructions.length]) {
                return false
            }
        }

        return true
    }

    private fun minLength(barcode: String): Int {
        val alphabet = barcode.toSet().toMutableSet()
        alphabet.remove('?')

        if (alphabet.isEmpty()) {
            return 1
        }

        return minLength(barcode, alphabet, "")
    }

    private fun minLength(barcode: String, alphabet: Set<Char>, instructions: String): Int {
        if (matches(barcode, instructions)) {
            return instructions.length
        }

        val c = barcode[instructions.length]
        if (c != '?') {
            return minLength(barcode, alphabet, instructions + c)
        }

        return alphabet.minOf { c ->
            minLength(barcode, alphabet, instructions + c)
        }
    }
}
