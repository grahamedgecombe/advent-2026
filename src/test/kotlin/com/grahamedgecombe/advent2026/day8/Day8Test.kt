package com.grahamedgecombe.advent2026.day8

import kotlin.test.Test
import kotlin.test.assertEquals

class Day8Test {
    @Test
    fun testPart1() {
        assertEquals("dceacbed", Day8.solvePart1(TEST_INPUT_1))
        assertEquals("nhkbmvwmdwkbmdnh", Day8.solvePart1(PROD_INPUT))
    }

    @Test
    fun testPart2() {
        assertEquals("edebcaac", Day8.solvePart2(TEST_INPUT_1))
        assertEquals("bdmvwnhkkwdnhkbm", Day8.solvePart2(PROD_INPUT))
    }

    private companion object {
        private val TEST_INPUT_1 = Day8.parse("""
            Seed: abcde
            Password start: 60
            Password length: 8
        """.trimIndent())
        private val PROD_INPUT = Day8.parse()
    }
}
