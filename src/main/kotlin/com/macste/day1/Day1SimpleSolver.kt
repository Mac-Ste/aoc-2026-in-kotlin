package com.macste.day1

const val TOP_IDS = 3

class Day1SimpleSolver: Day1Solver {

    override fun solve(ids: List<Int>): Long {
        if(ids.size < TOP_IDS)
            throw IllegalArgumentException("Not enough ids!")

        var acc = 1L
        ids.groupBy { it }
            .map { (key, value) -> key to value.size }
            .sortedByDescending { it.second }
            .take(TOP_IDS)
            .forEach { (id, count) -> acc *= id }

        return acc
    }
}