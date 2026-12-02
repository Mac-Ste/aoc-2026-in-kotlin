package com.macste.day1

const val NUMBER_OF_IDS = 3

class Day1DefaultSolver(
    private val numberOfIds: Int = NUMBER_OF_IDS
): Day1Solver {

    override fun solvePart1(ids: List<Int>): Long {
        return solve(ids, Direction.TOP)
    }

    override fun solvePart2(ids: List<Int>): Long {
        return solve(ids, Direction.BOTTOM)
    }

    private fun solve(ids: List<Int>, takeFrom: Direction): Long {
        if(ids.size < numberOfIds)
            throw IllegalArgumentException("Not enough ids!")

        var acc = 1L

        val sortedIds = ids.groupBy { it }
            .map { (key, value) -> key to value.size }
            .sortedByDescending { it.second }

        val topIds = when(takeFrom) {
            Direction.TOP -> sortedIds.take(numberOfIds)
            Direction.BOTTOM -> sortedIds.takeLast(numberOfIds)
        }

        topIds.forEach { (id, count) -> acc *= id }

        return acc
    }

    private enum class Direction{
        TOP, BOTTOM
    }
}