package com.grahamedgecombe.advent2026.day6

import com.grahamedgecombe.advent2026.Puzzle
import com.grahamedgecombe.advent2026.UnsolvableException
import kotlin.math.sqrt

object Day6 : Puzzle<Graph>(6) {
    private val CARDINAL_DIRECTIONS = listOf(
        -1 to 0,
        0 to -1,
        0 to 1,
        1 to 0,
    )

    override fun parse(input: Sequence<String>): Graph {
        val graph = Graph()

        for (line in input) {
            val parts = line.split('-', limit = 2)

            val left = parts[0].toInt()
            val right = parts[1].splitToSequence(',').map(String::toInt)

            for (node in right) {
                graph.addEdge(left, node)
            }
        }

        return graph
    }

    override fun solvePart1(input: Graph): Int {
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

        // middle node should be a singleton if we've solved it
        val middle = (size - 1) / 2
        return square[middle][middle].singleOrNull() ?: throw UnsolvableException()
    }
}
