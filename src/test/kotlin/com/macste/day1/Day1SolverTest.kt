package com.macste.day1

import java.io.File
import kotlin.test.assertEquals
import org.junit.jupiter.api.Test

class Day1SolverTest {
    val simpleInput = listOf(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76)
    val fullInput = File("input/day1.txt").readLines().map { it.toInt() }

    @Test
    fun `simple solver solves simple input for part 1` () {
        val day1DefaultSolver = Day1DefaultSolver()

        assertEquals(186276, day1DefaultSolver.solvePart1(simpleInput))
    }

    @Test
    fun `simple solver solves full input for part 1`() {
        val day1DefaultSolver = Day1DefaultSolver()

        assertEquals(165807936L, day1DefaultSolver.solvePart1(fullInput))
    }

    @Test
    fun `simple solver solves simple input for part 2` () {
        val day1DefaultSolver = Day1DefaultSolver()

        assertEquals(193050, day1DefaultSolver.solvePart2(simpleInput))
    }

    @Test
    fun `simple solver solves full input for part 2`() {
        val day1DefaultSolver = Day1DefaultSolver()

        assertEquals(302342992L, day1DefaultSolver.solvePart2(fullInput))
    }
}