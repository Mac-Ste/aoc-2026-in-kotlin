package com.macste.day1

import java.io.File
import kotlin.test.assertEquals
import org.junit.jupiter.api.Test

class Day1SolverTest {
    val simpleInput = listOf(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76)
    val fullInput = File("input/day1.txt").readLines().map { it.toInt() }

    @Test
    fun `simple solver solves simple input` () {
        val day1SimpleSolver = Day1SimpleSolver()

        assertEquals(186276, day1SimpleSolver.solve(simpleInput))
    }

    @Test
    fun `simple solver solves fullInput`() {
        val day1SimpleSolver = Day1SimpleSolver()

        assertEquals(165807936L, day1SimpleSolver.solve(fullInput))
    }
}