package com.grahamedgecombe.advent2026.day3

import kotlin.test.Test
import kotlin.test.assertEquals

class Day3Test {
    @Test
    fun testPart1() {
        assertEquals(1, Day3.solvePart1(TEST_INPUT_1))
        assertEquals(1, Day3.solvePart1(TEST_INPUT_2))
        assertEquals(1, Day3.solvePart1(TEST_INPUT_3))
        assertEquals(1, Day3.solvePart1(TEST_INPUT_4))
        assertEquals(2, Day3.solvePart1(TEST_INPUT_5))
        assertEquals(2, Day3.solvePart1(TEST_INPUT_6))
        assertEquals(2, Day3.solvePart1(TEST_INPUT_7))
        assertEquals(2, Day3.solvePart1(TEST_INPUT_8))
        assertEquals(5, Day3.solvePart1(TEST_INPUT_9))
        assertEquals(30, Day3.solvePart1(TEST_INPUT_10))
        assertEquals(413, Day3.solvePart1(PROD_INPUT))
    }

    @Test
    fun testPart2() {
        assertEquals(1, Day3.solvePart2(TEST_INPUT_11))
        assertEquals(1, Day3.solvePart2(TEST_INPUT_12))
        assertEquals(1, Day3.solvePart2(TEST_INPUT_13))
        assertEquals(1, Day3.solvePart2(TEST_INPUT_14))
        assertEquals(6, Day3.solvePart2(TEST_INPUT_15))
        assertEquals(6, Day3.solvePart2(TEST_INPUT_16))
        assertEquals(5, Day3.solvePart2(TEST_INPUT_17))
        assertEquals(196, Day3.solvePart2(TEST_INPUT_18))
        assertEquals(2467, Day3.solvePart2(PROD_INPUT))
    }

    private companion object {
        private val TEST_INPUT_1 = Day3.parse("""
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent())
        private val TEST_INPUT_2 = Day3.parse("""
            .#..#
            .....
            .....
            .#..#
            .....
        """.trimIndent())
        private val TEST_INPUT_3 = Day3.parse("""
            .....
            .....
            .##..
            .##..
            .....
        """.trimIndent())
        private val TEST_INPUT_4 = Day3.parse("""
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent())
        private val TEST_INPUT_5 = Day3.parse("""
            #..#
            .##.
            .##.
            #..#
        """.trimIndent())
        private val TEST_INPUT_6 = Day3.parse("""
            #...#
            .....
            ..#.#
            .....
            #.#.#
        """.trimIndent())
        private val TEST_INPUT_7 = Day3.parse("""
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
        """.trimIndent())
        private val TEST_INPUT_8 = Day3.parse("""
            .##..
            .##.#
            .....
            #.##.
            ..##.
        """.trimIndent())
        private val TEST_INPUT_9 = Day3.parse("""
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
        """.trimIndent())
        private val TEST_INPUT_10 = Day3.parse("""
            #####
            #####
            #####
            #####
            #####
        """.trimIndent())
        private val TEST_INPUT_11 = Day3.parse("""
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent())
        private val TEST_INPUT_12 = Day3.parse("""
            .#...
            ....#
            .....
            #....
            ...#.
        """.trimIndent())
        private val TEST_INPUT_13 = Day3.parse("""
            ..#..
            .....
            #...#
            .....
            ..#..
        """.trimIndent())
        private val TEST_INPUT_14 = Day3.parse("""
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
        """.trimIndent())
        private val TEST_INPUT_15 = Day3.parse("""
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
        """.trimIndent())
        private val TEST_INPUT_16 = Day3.parse("""
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
        """.trimIndent())
        private val TEST_INPUT_17 = Day3.parse("""
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent())
        private val TEST_INPUT_18 = Day3.parse("""
            #######
            #######
            #######
            #######
            #######
            #######
            #######
        """.trimIndent())
        private val PROD_INPUT = Day3.parse()
    }
}
