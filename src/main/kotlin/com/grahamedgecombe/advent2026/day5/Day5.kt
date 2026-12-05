package com.grahamedgecombe.advent2026.day5

import com.grahamedgecombe.advent2026.Puzzle

object Day5 : Puzzle<List<Button>>(5) {
    override fun parse(input: Sequence<String>): List<Button> {
        return input.single()
            .splitToSequence(' ')
            .map(Button::parse)
            .toList()
    }

    override fun solvePart1(input: List<Button>): Int {
        val numbers = mutableSetOf<Int>()
        press(input, 0, 3, numbers)
        return numbers.sum()
    }

    override fun solvePart2(input: List<Button>): Int {
        val numbers = mutableSetOf<Int>()

        val queue = ArrayDeque<Int>()
        queue.addFirst(0)

        while (true) {
            val value = queue.removeFirstOrNull() ?: break

            for (button in input) {
                val next = button.evaluate(value)
                if (next in 0 until 10_000 && numbers.add(next)) {
                    queue.addLast(next)
                }
            }
        }

        return numbers.sum()
    }

    private fun press(buttons: List<Button>, value: Int, remaining: Int, numbers: MutableSet<Int>) {
        numbers += value

        if (remaining == 0) {
            return
        }

        for (button in buttons) {
            press(buttons, button.evaluate(value), remaining - 1, numbers)
        }
    }
}
