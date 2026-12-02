package com.macste.day2.default


class RobotProgramExecution(
    private val robotProgram: RobotProgram,
) {
    fun execute(): Long {
        var currentPosition = 0
        var distance = 0L
        var currentInstruction: RobotProgram.ProgramInstruction? = robotProgram.nextInstruction()

        while( currentInstruction != null ) {
            val delta = if(currentPosition < currentInstruction.index) {
                currentInstruction.index - currentPosition
            } else {
                (RobotProgram.ProgramInstruction.maxIndex + 1) - (currentPosition - currentInstruction.index)
            }

            distance += delta
            currentPosition = currentInstruction.index
            currentInstruction = robotProgram.nextInstruction()
        }


        return distance
    }
}