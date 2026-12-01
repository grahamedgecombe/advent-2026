package com.grahamedgecombe.advent2026.day1

import com.grahamedgecombe.advent2026.Puzzle

object Day1 : Puzzle<List<Int>>(1) {
    override fun parse(input: Sequence<String>): List<Int> {
        return input.map(String::toInt).toList()
    }

    override fun solvePart1(input: List<Int>): Int {
        val freq = input.groupingBy { it }.eachCount()

        return freq.entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key }
            .fold(1, Int::times)
    }

    override fun solvePart2(input: List<Int>): Int {
        val freq = input.groupingBy { it }.eachCount()

        return freq.entries
            .sortedBy { it.value }
            .take(3)
            .map { it.key }
            .fold(1, Int::times)
    }
}
