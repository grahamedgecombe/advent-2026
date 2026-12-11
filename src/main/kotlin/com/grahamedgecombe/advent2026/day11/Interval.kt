package com.grahamedgecombe.advent2026.day11

import kotlin.math.max
import kotlin.math.min

data class Interval(val start: Long, val endExclusive: Long) {
    val isEmpty: Boolean
        get() = start >= endExclusive

    val isNotEmpty: Boolean
        get() = !isEmpty

    val size: Long
        get() = endExclusive - start

    infix fun intersect(other: Interval): Interval {
        return Interval(max(start, other.start), min(endExclusive, other.endExclusive))
    }

    infix fun union(other: Interval): Interval? {
        return if (start <= other.endExclusive && other.start <= endExclusive) {
            Interval(min(start, other.start), max(endExclusive, other.endExclusive))
        } else {
            null
        }
    }

    operator fun plus(value: Long): Interval {
        return Interval(saturatedAdd(start, value), saturatedAdd(endExclusive, value))
    }

    operator fun minus(value: Long): Interval {
        return plus(-value)
    }

    operator fun minus(other: Interval): Sequence<Interval> {
        return sequence {
            val left = Interval(start, min(endExclusive, other.start))
            if (left.isNotEmpty) {
                yield(left)
            }

            val right = Interval(max(start, other.endExclusive), endExclusive)
            if (right.isNotEmpty) {
                yield(right)
            }
        }
    }

    fun subtractFrom(value: Long): Interval {
        return Interval(saturatedAdd(saturatedMinus(value, endExclusive), 1), saturatedAdd(saturatedMinus(value, start), 1))
    }

    private fun saturatedAdd(a: Long, b: Long): Long {
        return when (a) {
            Long.MAX_VALUE, Long.MIN_VALUE -> a
            else -> a + b
        }
    }

    private fun saturatedMinus(a: Long, b: Long): Long {
        return when (b) {
            Long.MAX_VALUE -> Long.MIN_VALUE
            Long.MIN_VALUE -> Long.MAX_VALUE
            else -> a - b
        }
    }
}
