package com.grahamedgecombe.advent2026.util

object Bfs {
    interface Graph<T> {
        fun isGoal(node: T): Boolean
        fun getNeighbours(node: T): Sequence<T>
    }

    fun <T> search(graph: Graph<T>, vararg roots: T): Sequence<List<T>> {
        return search(graph, roots.toSet())
    }

    fun <T> search(graph: Graph<T>, roots: Set<T>): Sequence<List<T>> {
        val queue = ArrayDeque<T>()
        val parents = mutableMapOf<T, T>()

        queue.addAll(roots)

        return sequence {
            while (true) {
                val current = queue.removeFirstOrNull() ?: break
                if (graph.isGoal(current)) {
                    val path = mutableListOf<T>()

                    var node: T? = current
                    while (node != null) {
                        path += node
                        node = parents[node]
                    }

                    path.reverse()
                    yield(path)
                }

                for (neighbour in graph.getNeighbours(current)) {
                    if (parents.containsKey(neighbour) || neighbour in roots) {
                        continue
                    }

                    queue.addLast(neighbour)
                    parents[neighbour] = current
                }
            }
        }
    }
}
