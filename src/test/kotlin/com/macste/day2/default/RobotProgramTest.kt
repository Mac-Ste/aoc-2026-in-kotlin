package com.macste.day2.default

import com.macste.day2.default.RobotProgram.ProgramInstruction
import kotlin.test.assertEquals
import kotlin.test.assertNull
import org.junit.jupiter.api.Test


class RobotProgramTest {

    @Test
    fun `should return correct program instruction based on program`() {
        val program = "roygbv"
        val expectedInstructions = listOf(
            ProgramInstruction.RED,
            ProgramInstruction.ORANGE,
            ProgramInstruction.YELLOW,
            ProgramInstruction.GREEN,
            ProgramInstruction.BLUE,
            ProgramInstruction.VIOLET
        )

        val robotProgram = RobotProgram(program)

        for (i in program.indices) {
            val instruction = robotProgram.nextInstruction()
            assertEquals(expectedInstructions[i], instruction)
        }
    }

    @Test
    fun `should return null when reached the end of the program`() {
        val program = "rr"
        val robotProgram = RobotProgram(program)

        assertEquals(ProgramInstruction.RED, robotProgram.nextInstruction())
        assertEquals(ProgramInstruction.RED, robotProgram.nextInstruction())
        assertNull(robotProgram.nextInstruction())
    }

    @Test
    fun `should return null when encountered unknown code`() {
        val program = "u"

        assertNull(RobotProgram(program).nextInstruction())
    }

    @Test
    fun `should return correctly sorted program via sortingOrder`() {
        val programs = mapOf(
            "rybryb" to "rrbbyy",
            "vrvbvg" to "rvvvbg"
            )
        programs.forEach { (original, expectedSorted) ->
            assertEquals(expectedSorted, RobotProgram(original).sorted().program )
        }

    }
}