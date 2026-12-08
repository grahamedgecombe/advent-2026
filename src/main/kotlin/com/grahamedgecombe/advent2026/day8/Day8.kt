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
            start = input[1].toLong(),
            length = input[2].toInt(),
        )
    }

    override fun solvePart1(input: Input): String {
        return solve(input)
    }

    override fun solvePart2(input: Input): String {
        return solve(input.copy(start = input.start + 100000000000000))
    }

    private fun solve(input: Input): String {
        return String(CharArray(input.length) { i ->
            // switch to 0 indexing for simplicity
            charAt(input.seed, input.start + i.toLong() - 1)
        })
    }

    private tailrec fun charAt(seed: String, pos: Long): Char {
        // base case
        if (pos < seed.length) {
            return seed[pos.toInt()]
        }

        // find the step that copies this character into the state
        var step = 0L
        var len = seed.length.toLong()
        do {
            step++
            len += step
        } while (pos >= len)

        // this step copies the characters in the src range into the dest
        // range, in reverse
        val src = step - 1 until (step - 1 + step)
        val dest = (len - step) until len

        // find the position relative to the start of the dest range
        val posInDest = pos - dest.first

        // translate this into the position of the source character - note this
        // is relative to the start of the state, not the start of src
        val srcPos = src.last - posInDest
        return charAt(seed, srcPos)
    }
}
