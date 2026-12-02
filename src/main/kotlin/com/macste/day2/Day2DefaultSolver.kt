package com.macste.day2

import com.macste.day2.default.RobotProgram
import com.macste.day2.default.RobotProgramExecution

class Day2DefaultSolver : Day2Solver {
    override fun solvePart1(program: String): Long {
        val robotProgram = RobotProgram(program)
        return RobotProgramExecution(robotProgram).execute()
    }

    override fun solvePart2(program: String): Long {
        val robotProgram = RobotProgram(program).sorted()
        return RobotProgramExecution(robotProgram).execute()
    }
}