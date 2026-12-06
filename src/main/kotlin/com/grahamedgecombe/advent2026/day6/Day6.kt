package com.grahamedgecombe.advent2026.day6

import com.grahamedgecombe.advent2026.Puzzle
import com.grahamedgecombe.advent2026.UnsolvableException
import com.grahamedgecombe.advent2026.util.Vector2
import kotlin.math.sqrt

object Day6 : Puzzle<Array<IntArray>>(6) {
    private val CARDINAL_DIRECTIONS = listOf(
        -1 to 0,
        0 to -1,
        0 to 1,
        1 to 0,
    )

    override fun parse(input: Sequence<String>): Array<IntArray> {
        val graph = Graph()

        for (line in input) {
            val parts = line.split('-', limit = 2)

            val left = parts[0].toInt()
            val right = parts[1].splitToSequence(',').map(String::toInt)

            for (node in right) {
                graph.addEdge(left, node)
            }
        }

        return solve(graph)
    }

    override fun solvePart1(input: Array<IntArray>): Int {
        val middle = (input.size - 1) / 2
        return input[middle][middle]
    }

    override fun solvePart2(input: Array<IntArray>): String {
        return solvePart2(
            square = input,
            light1 = Vector2(47, 30),
            light2 = Vector2(29, 59),
            light3 = Vector2(56, 35),
            target = 2026,
        )
    }

    private fun solve(input: Graph): Array<IntArray> {
        // determine the side length of the square
        val size = sqrt(input.nodes.size.toDouble()).toInt()
        if (size * size != input.nodes.size) {
            throw UnsolvableException()
        }

        // side length must be odd for there to be a middle
        if (size % 2 == 0) {
            throw UnsolvableException()
        }

        // distinguish between corners, sides and interior nodes by number of edges
        val corners = mutableSetOf<Int>()
        val sides = mutableSetOf<Int>()
        val interior = mutableSetOf<Int>()

        for (node in input.nodes) {
            when (input.getEdges(node).size) {
                2 -> corners += node
                3 -> sides += node
                4 -> interior += node
                else -> throw UnsolvableException()
            }
        }

        // some basic sense checks
        if (corners.size != 4) {
            throw UnsolvableException()
        } else if (sides.size != (size - 2) * 4) {
            throw UnsolvableException()
        } else if (interior.size != (size - 2) * (size - 2)) {
            throw UnsolvableException()
        }

        // set up the candidates for each node in the square
        val square = Array(size) { y ->
            Array(size) { x ->
                val xEdge = x == 0 || x == size - 1
                val yEdge = y == 0 || y == size - 1

                when {
                    xEdge && yEdge -> corners
                    xEdge || yEdge -> sides
                    else -> interior
                }.toMutableSet()
            }
        }

        // constrain the square to a single orientation by setting up one of the corners
        val firstCorner = corners.firstOrNull() ?: throw UnsolvableException()
        var candidates = square[0][0]
        candidates.clear()
        candidates += firstCorner

        val firstNeighbours = input.getEdges(firstCorner).toList()
        if (firstNeighbours.size != 2) {
            throw UnsolvableException()
        }

        candidates = square[0][1]
        candidates.clear()
        candidates += firstNeighbours[0]

        candidates = square[1][0]
        candidates.clear()
        candidates += firstNeighbours[1]

        // iterate until we reach a fixed point
        val singletons = mutableSetOf<Int>()
        var changed: Boolean
        do {
            changed = false

            for ((y, row) in square.withIndex()) {
                for ((x, candidates) in row.withIndex()) {
                    // find singleton candidates
                    val value = candidates.singleOrNull() ?: continue
                    singletons += value

                    // apply constraints to neighbours
                    val edges = input.getEdges(value)

                    for ((dy, dx) in CARDINAL_DIRECTIONS) {
                        val y0 = y + dy
                        if (y0 !in 0 until size) {
                            continue
                        }

                        val x0 = x + dx
                        if (x0 !in 0 until size) {
                            continue
                        }

                        val neighbour = square[y0][x0]
                        changed = changed or neighbour.removeIf { it !in edges }
                    }
                }
            }

            // remove singleton candidates from non-singleton candidate sets
            for (row in square) {
                for (candidates in row) {
                    if (candidates.size > 1) {
                        changed = changed or candidates.removeAll(singletons)
                    }
                }
            }
        } while (changed)

        // return solution
        return Array(size) { y ->
            IntArray(size) { x ->
                square[y][x].singleOrNull() ?: throw UnsolvableException()
            }
        }
    }

    internal fun solvePart2(
        square: Array<IntArray>,
        light1: Vector2,
        light2: Vector2,
        light3: Vector2,
        target: Int,
    ): String {
        var square = square

        // make light 1 the origin
        val light2 = light2 - light1
        val light3 = light3 - light1

        for (i in 0 until 2) {
            for (j in 0 until 4) {
                // find actual positions of the lights relative to light 1
                val actualLight1 = find(square, 1)
                val actualLight2 = find(square, 2) - actualLight1
                val actualLight3 = find(square, 3) - actualLight1

                // if light 2 and light 3 are equal, we've found the correct orientation
                if (actualLight2 == light2 && actualLight3 == light3) {
                    // switch origin
                    val target = find(square, target) - actualLight1 + light1
                    return "${target.x},${target.y}"
                }

                square = rotate(square)
            }

            square = flip(square)
        }

        throw UnsolvableException()
    }

    private fun rotate(square: Array<IntArray>): Array<IntArray> {
        return Array(square.size) { y ->
            IntArray(square.size) { x ->
                square[square.size - x - 1][y]
            }
        }
    }

    private fun flip(square: Array<IntArray>): Array<IntArray> {
        return Array(square.size) { y ->
            IntArray(square.size) { x ->
                square[y][square.size - x - 1]
            }
        }
    }

    private fun find(square: Array<IntArray>, target: Int): Vector2 {
        for ((y, row) in square.withIndex()) {
            for ((x, value) in row.withIndex()) {
                if (value == target) {
                    return Vector2(x, y)
                }
            }
        }

        throw UnsolvableException()
    }
}
