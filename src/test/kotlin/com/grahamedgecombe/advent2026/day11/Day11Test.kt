package com.grahamedgecombe.advent2026.day11

import kotlin.test.Test
import kotlin.test.assertEquals

class Day11Test {
    @Test
    fun testPart1() {
        assertEquals(3545, Day11.solvePart1(TEST_INPUT_1))
        assertEquals(3475220307, Day11.solvePart1(PROD_INPUT))
    }

    @Test
    fun testPart2() {
        assertEquals(40, Day11.solvePart2(TEST_INPUT_1))
        assertEquals(144448761156520, Day11.solvePart2(PROD_INPUT))
    }

    private companion object {
        private val TEST_INPUT_1 = Day11.parse("""
            acc = acc + 48 if acc < 460
            acc = 1538 - acc
            acc = 2109 - acc if acc > 1055
            acc = acc + 513
            acc = acc + -8 if acc > 1554
            acc = 3937 - acc
            acc = 4773 - acc if acc > 2385
            acc = acc + 1 if acc > 2380
            acc = 4765 - acc if acc < 2382
            acc = acc + -1 if acc < 2384
            acc = 4769 - acc if acc < 2385
            acc = acc + -359
        """.trimIndent())
        private val PROD_INPUT = Day11.parse()
    }
}
