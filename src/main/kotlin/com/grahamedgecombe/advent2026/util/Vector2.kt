package com.grahamedgecombe.advent2026.util

data class Vector2(val x: Int, val y: Int) {
    operator fun plus(v: Vector2): Vector2 {
        return Vector2(x + v.x, y + v.y)
    }

    operator fun minus(v: Vector2): Vector2 {
        return Vector2(x - v.x, y - v.y)
    }

    companion object {
        val CARDINAL_DIRECTIONS = setOf(
            Vector2(-1, 0),
            Vector2(1, 0),
            Vector2(0, 1),
            Vector2(0, -1),
        )
    }
}
