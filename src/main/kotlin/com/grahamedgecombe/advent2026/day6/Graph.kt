package com.grahamedgecombe.advent2026.day6

class Graph {
    private val edges = mutableMapOf<Int, MutableSet<Int>>()
    val nodes: Set<Int> get() = edges.keys

    fun addEdge(a: Int, b: Int) {
        edges.getOrPut(a, ::mutableSetOf).add(b)
        edges.getOrPut(b, ::mutableSetOf).add(a)
    }

    fun getEdges(a: Int): Set<Int> {
        return edges[a] ?: emptySet()
    }
}
