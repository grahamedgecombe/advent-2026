package com.grahamedgecombe.advent2026.day2

import kotlin.test.Test
import kotlin.test.assertEquals

class Day2Test {
    @Test
    fun testPart1() {
        assertEquals(16, Day2.solvePart1("obbvb"))
        assertEquals(11, Day2.solvePart1("roygbv"))
        assertEquals(30, Day2.solvePart1("vbgyor"))
        assertEquals(35, Day2.solvePart1("vvvvvv"))
        assertEquals(3585, Day2.solvePart1(PROD_INPUT))
    }

    private companion object {
        private val PROD_INPUT = Day2.parse()
    }
}
