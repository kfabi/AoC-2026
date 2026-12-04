package de.kfabi.de.kfabi.aoc2026

import java.io.File
import kotlin.time.measureTimedValue

fun main() {
    AoC2026.runPuzzle(Day1)
}

object AoC2026 {
    fun runPuzzle(puzzle: Puzzle) {
        println("Running day ${puzzle.day}...")
        val testInput = readTestInput(puzzle)
        val input = readInput(puzzle)
        if (testInput != null) {
            println("part one on test input:")
            measureTimedValue {
                puzzle.part1(testInput)
            }.let(::println)
        }
        if (input != null) {
            println("part one on input:")
            measureTimedValue {
                puzzle.part1(input)
            }.let(::println)
        }
        if (testInput != null) {
            println("part two on test input:")
            measureTimedValue {
                puzzle.part2(testInput)
            }.let(::println)
        }
        if (input != null) {
            println("part two on input:")
            measureTimedValue {
                puzzle.part2(input)
            }.let(::println)
        }
        println("Done!")
        println()
    }

    fun readInput(puzzle: Puzzle) = File("input/day${puzzle.day}.txt").let {
        if (it.exists()) it.readLines() else null
    }


    fun readTestInput(puzzle: Puzzle) = File("input/day${puzzle.day}test.txt").let {
        if (it.exists()) it.readLines() else null
    }
}