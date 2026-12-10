package com.grahamedgecombe.advent2026.day9

import com.grahamedgecombe.advent2026.Puzzle
import com.grahamedgecombe.advent2026.UnsolvableException
import com.grahamedgecombe.advent2026.util.CharGrid
import com.grahamedgecombe.advent2026.util.Vector2

object Day9 : Puzzle<CharGrid>(9) {
    private val TILES = charArrayOf('|', '-', 'F', '7', 'L', 'J')
    private val SIDES = IntArray(128)
    private val WEIGHTS = mapOf(
        '|' to 2,
        '-' to 3,
        'F' to 5,
        '7' to 7,
        'L' to 11,
        'J' to 13,
    )

    init {
        SIDES['|'.code] = Side.Top.mask or Side.Bottom.mask
        SIDES['-'.code] = Side.Left.mask or Side.Right.mask
        SIDES['F'.code] = Side.Bottom.mask or Side.Right.mask
        SIDES['7'.code] = Side.Bottom.mask or Side.Left.mask
        SIDES['L'.code] = Side.Top.mask or Side.Right.mask
        SIDES['J'.code] = Side.Top.mask or Side.Left.mask
    }

    override fun parse(input: Sequence<String>): CharGrid {
        return CharGrid.parse(input.toList(), default = '#')
    }

    override fun solvePart1(input: CharGrid): Long {
        propagate(input, unknowns(input))
        return time(input)
    }

    override fun solvePart2(input: CharGrid): Long {
        val traces = input.width * input.height - input.count { (_, tile) -> tile == '#' }
        val solution = solve(input, traces, unknowns(input)) ?: throw UnsolvableException()
        return time(solution)
    }

    private fun time(grid: CharGrid): Long {
        return grid.sumOf { (v, tile) ->
            WEIGHTS.getOrDefault(tile, 0).toLong() * (v.x * 1000 + v.y + 1)
        }
    }

    private fun unknowns(grid: CharGrid): List<Vector2> {
        return grid.filter { (_, tile) -> tile == '.' }.map { it.first }
    }

    private fun neighbours(v: Vector2): List<Vector2> {
        return Side.entries.map { v + it.vector }
    }

    private fun propagate(grid: CharGrid, dirty: List<Vector2>) {
        val queue = ArrayDeque<Vector2>()
        queue += dirty

        while (true) {
            val v = queue.removeFirstOrNull() ?: break

            val candidate = candidates(grid, v.x, v.y).singleOrNull() ?: continue
            grid[v] = candidate

            for (side in Side.entries) {
                val neighbour = v + side.vector
                if (grid[neighbour] == '.') {
                    queue += neighbour
                }
            }
        }
    }

    private fun candidates(grid: CharGrid, x: Int, y: Int): List<Char> {
        var connected = 0
        var disconnected = 0

        for (side in Side.entries) {
            val neighbour = grid[x + side.vector.x, y + side.vector.y]
            if (neighbour == '.') {
                continue
            }

            if (side.opposite.mask and SIDES[neighbour.code] != 0) {
                connected = connected or side.mask
            } else {
                disconnected = disconnected or side.mask
            }
        }

        return TILES.filter { tile ->
            val sides = SIDES[tile.code]
            sides and connected == connected && sides and disconnected == 0
        }
    }

    private fun solve(grid: CharGrid, traces: Int, dirty: List<Vector2>): CharGrid? {
        propagate(grid, dirty)

        val status = check(grid, traces)
        if (status == Status.Valid) {
            return grid
        } else if (status == Status.Invalid) {
            return null
        }

        val (v, candidates) = bestCandidate(grid) ?: return null
        for (candidate in candidates) {
            val copy = CharGrid(grid)
            copy[v] = candidate

            val solution = solve(copy, traces, neighbours(v))
            if (solution != null) {
                return solution
            }
        }

        return null
    }

    private fun bestCandidate(grid: CharGrid): Pair<Vector2, List<Char>>? {
        var best: Pair<Vector2, List<Char>>? = null

        for (y in 0 until grid.height) {
            for (x in 0 until grid.width) {
                val tile = grid[x, y]
                if (tile != '.') {
                    continue
                }

                val candidates = candidates(grid, x, y)
                if (candidates.isEmpty()) {
                    return null
                }

                if (best == null || candidates.size < best.second.size) {
                    best = Pair(Vector2(x, y), candidates)
                }
            }
        }

        return best
    }

    private fun check(grid: CharGrid, traces: Int): Status {
        val visited = BooleanArray(grid.width * grid.height)

        for (y in 0 until grid.height) {
            for (x in 0 until grid.width) {
                val tile = grid[x, y]
                if (tile == '.' || tile == '#' || visited[y * grid.width + x]) {
                    continue
                }

                val cycleLen = walk(grid, Vector2(x, y), visited) ?: continue
                return if (cycleLen == traces) {
                    Status.Valid
                } else {
                    Status.Invalid
                }
            }
        }

        return Status.Unsure
    }

    private fun next(grid: CharGrid, current: Vector2, prev: Vector2?): Vector2? {
        val sides = SIDES[grid[current].code]

        for (side in Side.entries) {
            if (side.mask and sides == 0) {
                continue
            }

            val next = current + side.vector
            if (next == prev) {
                continue
            }

            if (side.opposite.mask and SIDES[grid[next].code] != 0) {
                return next
            }
        }

        return null
    }

    private fun walk(grid: CharGrid, start: Vector2, visited: BooleanArray): Int? {
        var len = 1
        var prev: Vector2? = null
        var current = start
        visited[current.y * grid.width + current.x] = true

        while (true) {
            val next = next(grid, current, prev)
            if (next == null) {
                return null // dead end
            } else if (next == start) {
                return len // cycle
            }

            val index = next.y * grid.width + next.x
            if (visited[index]) {
                return null // visited in a different cycle
            }
            visited[index] = true

            prev = current
            current = next
            len++
        }
    }
}
