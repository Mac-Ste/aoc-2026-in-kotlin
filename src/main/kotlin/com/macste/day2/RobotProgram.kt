package com.macste.day2

class RobotProgram(
    private val program: String
) {
    private var programCounter = 0

    fun nextInstruction(): ProgramInstruction? {
        return if(programCounter < program.length) {
            val currentCode = program[programCounter]
            val currentInstruction = ProgramInstruction.byCodeLookup[currentCode]
            programCounter++
            currentInstruction
        } else {
            null
        }
    }

    enum class ProgramInstruction(
        val index: Int,
        val code: Char
    ) {
        RED(0, 'r'),
        ORANGE(1, 'o'),
        YELLOW(2,'y'),
        GREEN(3, 'g'),
        BLUE(4, 'b'),
        VIOLET(5,'v');

        companion object {
            val byCodeLookup = entries.associateBy(ProgramInstruction::code)
            val byIndexLookup = entries.associateBy(ProgramInstruction::index)
            val maxIndex = entries.maxOf { it.index }
        }
    }
}