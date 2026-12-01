package com.grahamedgecombe.advent2026.day1

import kotlin.test.Test
import kotlin.test.assertEquals

class Day1Test {
    @Test
    fun testPart1() {
        assertEquals(186276, Day1.solvePart1(TEST_INPUT_1))
        assertEquals(129518750, Day1.solvePart1(PROD_INPUT))
    }

    @Test
    fun testPart2() {
        assertEquals(193050, Day1.solvePart2(TEST_INPUT_1))
        assertEquals(284756420, Day1.solvePart2(PROD_INPUT))
    }

    private companion object {
        private val TEST_INPUT_1 = Day1.parse("""
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """.trimIndent())
        private val PROD_INPUT = Day1.parse()
    }
}
