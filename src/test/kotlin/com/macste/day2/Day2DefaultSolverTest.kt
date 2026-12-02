package com.macste.day2

import java.io.File
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day2DefaultSolverTest {
    val fullInput = File("input/day2.txt").readText()

    @Test
    fun `solver should correctly solve part 1 of day 2 puzzle` () {
        val solver = Day2DefaultSolver()

        assertEquals(3840L, solver.solvePart1(fullInput))
    }

    @Test
    fun `solver should correctly solve exmples for part 2 of day 2 puzzle` () {
        val solver = Day2DefaultSolver()

        val examples = mapOf(
            "rybryb" to 32L,
            "vrvbvg" to 33L,
            "groovyyoyo" to 55L,
            "roygbvroygbvroygbv" to 103L
        )

        examples.forEach { (program, expectedDistance) ->
            assertEquals(expectedDistance, solver.solvePart2(program))
        }
    }

    @Test
    fun `solver should correctly solve part 2 of day 2 puzzle` () {
        val solver = Day2DefaultSolver()

        assertEquals(6493L, solver.solvePart2(fullInput))
    }
}