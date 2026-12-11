package com.grahamedgecombe.advent2026.day11

sealed interface Condition {
    object Always : Condition {
        override fun eval(acc: Long): Boolean {
            return true
        }

        override val trueInterval = Interval(Long.MIN_VALUE, Long.MAX_VALUE)
    }

    data class IfLessThan(val y: Long) : Condition {
        override fun eval(acc: Long): Boolean {
            return acc < y
        }

        override val trueInterval = Interval(Long.MIN_VALUE, y)
    }

    data class IfGreaterThan(val y: Long) : Condition {
        override fun eval(acc: Long): Boolean {
            return acc > y
        }

        override val trueInterval = Interval(y + 1, Long.MAX_VALUE)
    }

    fun eval(acc: Long): Boolean
    val trueInterval: Interval
}
