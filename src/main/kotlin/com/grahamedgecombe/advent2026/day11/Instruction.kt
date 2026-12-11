package com.grahamedgecombe.advent2026.day11

data class Instruction(
    val operation: Operation,
    val condition: Condition,
) {
    fun eval(acc: Long): Long {
        return if (condition.eval(acc)) {
            operation.eval(acc)
        } else {
            acc
        }
    }

    companion object {
        private val REGEX = Regex("acc = (?:acc|(-?\\d+)) ([+-]) (?:acc|(-?\\d+))(?: if acc ([<>]) (-?\\d+))?")

        fun parse(str: String): Instruction {
            val m = REGEX.matchEntire(str) ?: throw IllegalArgumentException()
            if (m.groupValues.size < 4) {
                throw IllegalArgumentException()
            }

            val operation = when (m.groupValues[2]) {
                "+" -> Operation.Add(m.groupValues[3].toLong())
                "-" -> Operation.Subtract(m.groupValues[1].toLong())
                else -> throw IllegalArgumentException()
            }

            val condition = when (m.groupValues[4]) {
                ">" -> Condition.IfGreaterThan(m.groupValues[5].toLong())
                "<" -> Condition.IfLessThan(m.groupValues[5].toLong())
                "" -> Condition.Always
                else -> throw IllegalArgumentException()
            }

            return Instruction(operation, condition)
        }
    }
}
