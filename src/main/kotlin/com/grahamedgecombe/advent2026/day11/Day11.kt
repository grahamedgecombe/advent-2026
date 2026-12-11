package com.grahamedgecombe.advent2026.day11

import com.grahamedgecombe.advent2026.Puzzle

object Day11 : Puzzle<List<Instruction>>(11) {
    override fun parse(input: Sequence<String>): List<Instruction> {
        return input.map(Instruction::parse).toList()
    }

    override fun solvePart1(input: List<Instruction>): Long {
        var acc = 2026L
        for (insn in input) {
            acc = insn.eval(acc)
        }
        return acc
    }

    override fun solvePart2(input: List<Instruction>): Long {
        var intervals = listOf(Interval(2026, 2027))

        for (insn in input.reversed()) {
            intervals = intervals.flatMap { after ->
                sequence {
                    // Assume the condition was false.
                    //
                    // This means the accumulator didn't change, but we know the
                    // possible values of the accumulator can't include the
                    // values that make the condition true. We therefore remove
                    // those from the interval set.
                    yieldAll(after - insn.condition.trueInterval)

                    // Assume the condition was true.
                    //
                    // This means the accumulator changed, so we need to run
                    // the operation in reverse.
                    val before = insn.operation.reverseEval(after)

                    // As the condition was true, we know that the accumulator
                    // before the operation must intersect with the values that
                    // make the condition true.
                    yield(before intersect insn.condition.trueInterval)
                }
            }.merge()
        }

        return intervals.sumOf(Interval::size)
    }

    private fun List<Interval>.merge(): List<Interval> {
        val merged = mutableListOf<Interval>()
        val sorted = filter(Interval::isNotEmpty).sortedBy(Interval::start)

        for (interval in sorted) {
            val previous = merged.lastOrNull()

            val union = if (previous != null) {
                previous union interval
            } else {
                null
            }

            if (union != null) {
                merged[merged.size - 1] = union
            } else {
                merged += interval
            }
        }

        return merged
    }
}
