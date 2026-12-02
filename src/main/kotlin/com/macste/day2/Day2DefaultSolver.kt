package com.macste.day2

class Day2DefaultSolver: Day2Solver {
    override fun solvePart1(program: String): Long {
        val robotProgram = RobotProgram(program)
        return RobotProgramExecution(robotProgram).execute()
    }

    override fun solvePart2(program: String): Long {
        TODO("Not yet implemented")
    }
}