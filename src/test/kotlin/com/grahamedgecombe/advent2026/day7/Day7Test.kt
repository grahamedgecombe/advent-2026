package com.grahamedgecombe.advent2026.day7

import kotlin.test.Test
import kotlin.test.assertEquals

class Day7Test {
    @Test
    fun testPart1() {
        assertEquals("10185,13797", Day7.solvePart1(TEST_INPUT_1))
        assertEquals("14770,18422", Day7.solvePart1(PROD_INPUT))
    }

    @Test
    fun testPart2() {
        assertEquals("10783,16349", Day7.solvePart2(PROD_INPUT))
    }

    private companion object {
        private val TEST_INPUT_1 = Day7.parse("""
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
        """.trimIndent())
        private val PROD_INPUT = Day7.parse()
    }
}
