package com.grahamedgecombe.advent2026.day11

sealed interface Operation {
    data class Add(val x: Long) : Operation {
        override fun eval(acc: Long): Long {
            return acc + x
        }
    }

    data class Subtract(val x: Long) : Operation {
        override fun eval(acc: Long): Long {
            return x - acc
        }
    }

    fun eval(acc: Long): Long
}
