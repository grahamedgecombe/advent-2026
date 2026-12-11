package com.grahamedgecombe.advent2026.day11

sealed interface Operation {
    data class Add(val x: Long) : Operation {
        override fun eval(acc: Long): Long {
            return acc + x
        }

        override fun reverseEval(interval: Interval): Interval {
            return interval - x
        }
    }

    data class Subtract(val x: Long) : Operation {
        override fun eval(acc: Long): Long {
            return x - acc
        }

        override fun reverseEval(interval: Interval): Interval {
            return interval.subtractFrom(x)
        }
    }

    fun eval(acc: Long): Long
    fun reverseEval(interval: Interval): Interval
}
