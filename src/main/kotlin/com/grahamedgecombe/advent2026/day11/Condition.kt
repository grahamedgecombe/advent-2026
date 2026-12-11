package com.grahamedgecombe.advent2026.day11

sealed interface Condition {
    object Always : Condition {
        override fun eval(acc: Long): Boolean {
            return true
        }
    }

    data class IfLessThan(val y: Long) : Condition {
        override fun eval(acc: Long): Boolean {
            return acc < y
        }
    }

    data class IfGreaterThan(val y: Long) : Condition {
        override fun eval(acc: Long): Boolean {
            return acc > y
        }
    }

    fun eval(acc: Long): Boolean
}
