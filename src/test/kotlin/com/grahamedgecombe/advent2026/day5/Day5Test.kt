package com.grahamedgecombe.advent2026.day5

import kotlin.test.Test
import kotlin.test.assertEquals

class Day5Test {
    @Test
    fun testPart1() {
        assertEquals(4268, Day5.solvePart1(TEST_INPUT_1))
        assertEquals(24972, Day5.solvePart1(PROD_INPUT))
    }

    @Test
    fun testPart2() {
        assertEquals(35332647, Day5.solvePart2(TEST_INPUT_1))
        assertEquals(38828852, Day5.solvePart2(PROD_INPUT))
    }

    private companion object {
        private val TEST_INPUT_1 = Day5.parse("""
            [9] [*9] [/2] [1->9] [oct] [bksp]
        """.trimIndent())
        private val PROD_INPUT = Day5.parse()
    }
}
