package com.grahamedgecombe.advent2026.day6

import kotlin.test.Test
import kotlin.test.assertEquals

class Day6Test {
    @Test
    fun testPart1() {
        assertEquals(6, Day6.solvePart1(TEST_INPUT_1))
        assertEquals(1282, Day6.solvePart1(PROD_INPUT))
    }

    private companion object {
        private val TEST_INPUT_1 = Day6.parse("""
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
        """.trimIndent())
        private val PROD_INPUT = Day6.parse()
    }
}
