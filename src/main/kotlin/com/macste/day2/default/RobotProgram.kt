package com.macste.day2.default

class RobotProgram(
    val program: String
) {
    private var programCounter = 0

    fun nextInstruction(): ProgramInstruction? {
        return if (programCounter < program.length) {
            val currentCode = program[programCounter]
            val currentInstruction = ProgramInstruction.byCodeLookup[currentCode]
            programCounter++
            currentInstruction
        } else {
            null
        }
    }

    fun sorted(): RobotProgram = RobotProgram(
        program.mapNotNull { ProgramInstruction.byCodeLookup[it] }
            .sortedBy { it.sortingOrder }
            .map { it.code }
            .joinToString("")
    )

    enum class ProgramInstruction(
        val index: Int,
        val code: Char,
        val sortingOrder: Int
    ) {
        RED(0, 'r', 0),
        ORANGE(1, 'o', 5),
        YELLOW(2, 'y', 4),
        GREEN(3, 'g', 3),
        BLUE(4, 'b', 2),
        VIOLET(5, 'v', 1);

        companion object {
            val byCodeLookup = entries.associateBy(ProgramInstruction::code)
            val byIndexLookup = entries.associateBy(ProgramInstruction::index)
            val maxIndex = entries.maxOf { it.index }
        }
    }
}