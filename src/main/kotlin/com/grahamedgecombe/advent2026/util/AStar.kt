package com.grahamedgecombe.advent2026.util

import java.util.PriorityQueue
import kotlin.math.min

object AStar {
    interface Graph<T> {
        fun isGoal(node: T): Boolean
        fun getNeighbours(node: T): Sequence<Neighbour<T>>
        fun getCost(node: T): Int
    }

    data class Neighbour<T>(val node: T, val length: Int)
    data class Path<T>(val nodes: List<T>, val distance: Int)

    private fun saturatedAdd(a: Int, b: Int): Int {
        val sum = a.toLong() + b
        return min(sum, Int.MAX_VALUE.toLong()).toInt()
    }

    fun <T> search(graph: Graph<T>, vararg roots: T): Sequence<Path<T>> {
        return search(graph, roots.asIterable())
    }

    fun <T> search(graph: Graph<T>, roots: Iterable<T>): Sequence<Path<T>> {
        val closed = mutableSetOf<T>()
        val open = mutableSetOf<T>()
        val parents = mutableMapOf<T, T>()
        val fScore = mutableMapOf<T, Int>()
        val gScore = mutableMapOf<T, Int>()

        val openQueue = PriorityQueue(compareBy<T> { node -> fScore.getOrDefault(node, Int.MAX_VALUE) })

        for (root in roots) {
            open += root
            openQueue += root
            fScore[root] = graph.getCost(root)
            gScore[root] = 0
        }

        return sequence {
            while (true) {
                val current = openQueue.poll() ?: break
                if (graph.isGoal(current)) {
                    val path = mutableListOf<T>()

                    var node: T? = current
                    while (node != null) {
                        path += node
                        node = parents[node]
                    }

                    path.reverse()
                    yield(Path(path, gScore[current]!!))
                }

                open -= current
                closed += current

                for ((neighbour, length) in graph.getNeighbours(current)) {
                    if (neighbour in closed) {
                        continue
                    }

                    val tentativeGScore = saturatedAdd(gScore.getOrDefault(current, Int.MAX_VALUE), length)
                    if (neighbour !in open) {
                        open += neighbour
                    } else if (tentativeGScore >= gScore.getOrDefault(neighbour, Int.MAX_VALUE)) {
                        continue
                    } else {
                        openQueue -= neighbour
                    }

                    parents[neighbour] = current
                    fScore[neighbour] = tentativeGScore + graph.getCost(neighbour)
                    gScore[neighbour] = tentativeGScore

                    openQueue += neighbour
                }
            }
        }
    }
}
