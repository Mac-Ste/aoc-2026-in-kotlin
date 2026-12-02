package com.macste.day2.default

import kotlin.test.assertEquals
import org.junit.jupiter.api.Test


class RobotProgramExecutionTest {

    @Test
    fun `robot program execution should return correct distance` () {
        val cases = mapOf(
            "roygbv" to 11L,
            "vbgyor" to 30L,
            "vvvvvv" to 35L
        )

        cases.forEach { program, distance ->
            val robotProgram = RobotProgram(program)
            val robotProgramExecution = RobotProgramExecution(robotProgram)
            assertEquals(distance, robotProgramExecution.execute())
        }
    }
}