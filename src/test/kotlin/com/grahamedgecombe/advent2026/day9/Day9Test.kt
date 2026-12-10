package com.grahamedgecombe.advent2026.day9

import kotlin.test.Test
import kotlin.test.assertEquals

class Day9Test {
    @Test
    fun testPart1() {
        assertEquals(290521, Day9.solvePart1(TEST_INPUT_1))
        assertEquals(50104, Day9.solvePart1(TEST_INPUT_2))
        assertEquals(1853455, Day9.solvePart1(TEST_INPUT_3))
        assertEquals(7975420938, Day9.solvePart1(PROD_INPUT))
    }

    @Test
    fun testPart2() {
        assertEquals(662985, Day9.solvePart2(TEST_INPUT_1))
        assertEquals(2663193, Day9.solvePart2(TEST_INPUT_3))
        assertEquals(8776924393, Day9.solvePart2(PROD_INPUT))
    }

    private companion object {
        private val TEST_INPUT_1 = Day9.parse("""
            ...#..
            ......
            F...F.
            L..7..
            ......
            ...#..
        """.trimIndent())
        private val TEST_INPUT_2 = Day9.parse("""
            F-7
            |#|
            L-J
        """.trimIndent())
        private val TEST_INPUT_3 = Day9.parse("""
            ..........
            .|.F..|...
            ..|....-..
            ...L.F-..J
            L...#...-.
            .....-...|
            ..7#L..|..
            |.........
            ..||..-.-.
            ..........
        """.trimIndent())
        private val PROD_INPUT = Day9.parse()
    }
}
