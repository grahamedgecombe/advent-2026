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
}
