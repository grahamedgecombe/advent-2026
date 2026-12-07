package com.grahamedgecombe.advent2026.day7

import com.grahamedgecombe.advent2026.util.Vector2

sealed interface Location {
    data class Absolute(val v: Vector2) : Location
    data class Relative(val v: Vector2, val origin: String) : Location
    data class Between(val a: String, val b: String) : Location

    companion object {
        private val ABSOLUTE_REGEX = Regex("at (\\d+),(\\d+)")
        private val RELATIVE_REGEX = Regex("([-+]\\d+),([-+]\\d+) from ([A-Z]+)")
        private val BETWEEN_REGEX = Regex("between ([A-Z]+) and ([A-Z]+)")

        fun parse(str: String): Location {
            var m = ABSOLUTE_REGEX.matchEntire(str)
            if (m != null) {
                val (x, y) = m.destructured
                return Absolute(Vector2(x.toInt(), y.toInt()))
            }

            m = RELATIVE_REGEX.matchEntire(str)
            if (m != null) {
                val (x, y, origin) = m.destructured
                return Relative(Vector2(x.toInt(), y.toInt()), origin)
            }

            m = BETWEEN_REGEX.matchEntire(str)
            if (m != null) {
                val (a, b) = m.destructured
                return Between(a, b)
            }

            throw IllegalArgumentException()
        }
    }
}
