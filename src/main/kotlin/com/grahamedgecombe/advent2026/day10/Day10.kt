package com.grahamedgecombe.advent2026.day10

import com.grahamedgecombe.advent2026.Puzzle
import com.grahamedgecombe.advent2026.UnsolvableException
import com.grahamedgecombe.advent2026.util.AStar
import com.grahamedgecombe.advent2026.util.Bfs
import com.grahamedgecombe.advent2026.util.CharGrid
import com.grahamedgecombe.advent2026.util.Vector2

object Day10 : Puzzle<List<CharGrid>>(10) {
    override fun parse(input: Sequence<String>): List<CharGrid> {
        return buildList {
            val current = mutableListOf<String>()

            for (line in input) {
                if (line.isEmpty()) {
                    if (current.isNotEmpty()) {
                        add(CharGrid.parse(current, '#'))
                        current.clear()
                    }
                } else {
                    current += line
                }
            }

            if (current.isNotEmpty()) {
                add(CharGrid.parse(current, '#'))
            }
        }
    }

    override fun solvePart1(input: List<CharGrid>): Long {
        return input.fold(1L) { acc, grid ->
            acc * solve(grid)
        }
    }

    override fun solvePart2(input: List<CharGrid>): Long {
        return input.fold(1L) { acc, grid ->
            acc * solvePart2(grid)
        }
    }

    private fun partition(grid: CharGrid): List<List<Vector2>> {
        val visited = mutableSetOf<Vector2>()
        val partitions = mutableListOf<List<Vector2>>()

        for ((start, tile) in grid) {
            if (tile != '@' || !visited.add(start)) {
                continue
            }

            val partition = mutableListOf<Vector2>()
            val queue = ArrayDeque<Vector2>()
            queue += start

            while (true) {
                val v = queue.removeFirstOrNull() ?: break
                if (grid[v] == '@') {
                    partition += v
                }

                for (d in Vector2.CARDINAL_DIRECTIONS) {
                    val next = v + d
                    if (grid[next] != '#' && visited.add(next)) {
                        queue += next
                    }
                }
            }

            partitions += partition
        }

        return partitions
    }

    private fun solve(grid: CharGrid): Int {
        val graph = Graph(grid)

        return partition(grid).sumOf { partition ->
            val path = Bfs.search(graph, partition).firstOrNull() ?: throw UnsolvableException()
            path.size - 1
        }
    }

    private fun solvePart2(grid: CharGrid): Int {
        val graph = BroadcastGraph(grid)
        val root = grid.filter { (_, tile) -> tile == '@' }.map { it.first }.toList()
        val path = AStar.search(graph, root).firstOrNull() ?: throw UnsolvableException()
        return path.nodes.size - 1
    }
}
