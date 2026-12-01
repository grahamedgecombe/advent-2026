package com.grahamedgecombe.advent2026.day1

import com.grahamedgecombe.advent2026.Puzzle

object Day1 : Puzzle<List<Int>>(1) {
    override fun parse(input: Sequence<String>): List<Int> {
        val freq = input.map(String::toInt).groupingBy { it }.eachCount()
        return freq.entries.sortedBy { it.value }.map { it.key }
    }

    override fun solvePart1(input: List<Int>): Int {
        return input.takeLast(3).fold(1, Int::times)
    }

    override fun solvePart2(input: List<Int>): Int {
        return input.take(3).fold(1, Int::times)
    }
}
