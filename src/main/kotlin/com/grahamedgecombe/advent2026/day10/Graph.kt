package com.grahamedgecombe.advent2026.day10

import com.grahamedgecombe.advent2026.util.Bfs
import com.grahamedgecombe.advent2026.util.CharGrid
import com.grahamedgecombe.advent2026.util.Vector2

class Graph(val grid: CharGrid) : Bfs.Graph<List<Vector2>> {
    override fun isGoal(node: List<Vector2>): Boolean {
        return node.all { v -> grid[v] == 'S' }
    }

    override fun getNeighbours(node: List<Vector2>): Sequence<List<Vector2>> {
        return sequence {
            for ((i, v) in node.withIndex()) {
                for (d in Vector2.CARDINAL_DIRECTIONS) {
                    val next = v + d
                    if (grid[next] == '#' || next in node) {
                        continue
                    }

                    val copy = node.toMutableList()
                    copy[i] = next
                    yield(copy)
                }
            }
        }
    }
}
