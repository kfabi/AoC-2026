package de.kfabi.de.kfabi.aoc2026

import java.io.File
import kotlin.time.measureTimedValue

fun main() {
    AoC2026.runPuzzle(Day2)
}

object AoC2026 {
    fun runPuzzle(puzzle: Puzzle) {
        with(puzzle) {
            println("Running day ${day}...")
            val testInput = readTestInput(puzzle)
            val input = readInput(puzzle)
            if (testInput != null) {
                println("part one on test input:")
                measureTimedValue {
                    testInput.part1()
                }.let(::println)
            }
            if (input != null) {
                println("part one on input:")
                measureTimedValue {
                    input.part1()
                }.let(::println)
            }
            if (testInput != null) {
                println("part two on test input:")
                measureTimedValue {
                    testInput.part2()
                }.let(::println)
            }
            if (input != null) {
                println("part two on input:")
                measureTimedValue {
                    input.part2()
                }.let(::println)
            }
            println("Done!")
            println()
        }
    }

    fun readInput(puzzle: Puzzle) = File("input/day${puzzle.day}.txt").let {
        if (it.exists()) it.readLines() else null
    }


    fun readTestInput(puzzle: Puzzle) = File("input/day${puzzle.day}test.txt").let {
        if (it.exists()) it.readLines() else null
    }
}