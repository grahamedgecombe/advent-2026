package com.grahamedgecombe.advent2026.day10

import kotlin.test.Test
import kotlin.test.assertEquals

class Day10Test {
    @Test
    fun testPart1() {
        assertEquals(48384, Day10.solvePart1(TEST_INPUT_1))
        assertEquals(32281804800, Day10.solvePart1(PROD_INPUT))
    }

    @Test
    fun testPart2() {
        assertEquals(11424, Day10.solvePart2(TEST_INPUT_1))
        assertEquals(689375232, Day10.solvePart2(PROD_INPUT))
    }

    private companion object {
        private val TEST_INPUT_1 = Day10.parse("""
            ###################
            #@#...#@....#@....#
            #.#.#.#.###.#.#####
            #...#.#.#.#.#.#...#
            #.#####.#.#.#.#.#.#
            #....S#...#S#...#S#
            ###################

            #########################
            #@..#.#@....#@..#.#@....#
            #.###.#.#####.#.#.#####.#
            #.....#.#...#.#.#.#.#...#
            #####.#.#.###.###.#.#.###
            #....S#....S#....S#....S#
            #########################

            #########################
            #@..#...#@....#.#@......#
            #.#.#.#.#.#####.#.#.#####
            #.#...#.#.#.....#.#.....#
            #.#######.#.###.#.#####.#
            #...#...#.#...#.#.#...#.#
            #.#.#.###.###.#.#.###.#.#
            #.#....S#.....#S#...#..S#
            #########################
        """.trimIndent())
        private val PROD_INPUT = Day10.parse()
    }
}
