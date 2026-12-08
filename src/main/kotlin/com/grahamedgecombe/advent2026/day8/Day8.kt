package com.grahamedgecombe.advent2026.day8

import com.grahamedgecombe.advent2026.Puzzle

object Day8 : Puzzle<Input>(8) {
    override fun parse(input: Sequence<String>): Input {
        val input = input.map { line ->
            val parts = line.split(": ", limit = 2)
            if (parts.size != 2) {
                throw IllegalArgumentException()
            }
            parts[1]
        }.toList()
        if (input.size != 3) {
            throw IllegalArgumentException()
        }

        return Input(
            seed = input[0],
            start = input[1].toInt(),
            length = input[2].toInt(),
        )
    }

    override fun solvePart1(input: Input): String {
        var state = input.seed
        var step = 1

        do {
            state += state.substring(step - 1, (step - 1) + step).reversed()
            step++
        } while (state.length < (input.start - 1) + input.length)

        return state.substring(input.start - 1, (input.start - 1) + input.length)
    }
}
