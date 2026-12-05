package com.grahamedgecombe.advent2026.day4

import kotlin.test.Test
import kotlin.test.assertEquals

class Day4Test {
    @Test
    fun testPart1() {
        assertEquals(16, Day4.solvePart1(TEST_INPUT_1))
        assertEquals(8126, Day4.solvePart1(PROD_INPUT))
    }

    @Test
    fun testPart2() {
        assertEquals(16, Day4.solvePart2(TEST_INPUT_2))
        assertEquals(1746, Day4.solvePart2(PROD_INPUT))
    }

    private companion object {
        private val TEST_INPUT_1 = Day4.parse("""
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
        """.trimIndent())
        private val TEST_INPUT_2 = Day4.parse("""
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
        """.trimIndent())
        private val PROD_INPUT = Day4.parse()
    }
}
