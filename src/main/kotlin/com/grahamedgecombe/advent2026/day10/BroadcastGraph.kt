package com.grahamedgecombe.advent2026.day10

import com.grahamedgecombe.advent2026.util.AStar
import com.grahamedgecombe.advent2026.util.CharGrid
import com.grahamedgecombe.advent2026.util.Vector2

class BroadcastGraph(val grid: CharGrid) : AStar.Graph<List<Vector2>> {
    private val distances = Array(grid.height) {
        IntArray(grid.width) {
            Int.MAX_VALUE
        }
    }

    init {
        val queue = ArrayDeque<Vector2>()

        for ((v, tile) in grid) {
            if (tile == 'S') {
                distances[v.y][v.x] = 0
                queue += v
            }
        }

        while (true) {
            val v = queue.removeFirstOrNull() ?: break
            val distance = distances[v.y][v.x] + 1

            for (d in Vector2.CARDINAL_DIRECTIONS) {
                val next = v + d
                if (grid[next] == '#') {
                    continue
                }

                if (distance < distances[next.y][next.x]) {
                    distances[next.y][next.x] = distance
                    queue += next
                }
            }
        }
    }

    override fun isGoal(node: List<Vector2>): Boolean {
        return node.all { v -> grid[v] == 'S' }
    }

    override fun getNeighbours(node: List<Vector2>): Sequence<AStar.Neighbour<List<Vector2>>> {
        return sequence {
            for (d in Vector2.CARDINAL_DIRECTIONS) {
                val copy = node.toMutableList()
                for (i in copy.indices) {
                    val next = copy[i] + d
                    if (grid[next] == '#') {
                        continue
                    }
                    copy[i] = next
                }
                yield(AStar.Neighbour(copy, 1))
            }
        }
    }

    override fun getCost(node: List<Vector2>): Int {
        return node.maxOf { v -> distances[v.y][v.x] }
    }
}
