package com.grahamedgecombe.advent2026.day9

import com.grahamedgecombe.advent2026.util.Vector2

enum class Side(val vector: Vector2) {
    Top(Vector2(0, -1)),
    Left(Vector2(-1, 0)),
    Right(Vector2(1, 0)),
    Bottom(Vector2(0, 1));

    val mask = 1 shl ordinal

    val opposite: Side
        get() = when (this) {
            Top -> Bottom
            Left -> Right
            Right -> Left
            Bottom -> Top
        }
}
