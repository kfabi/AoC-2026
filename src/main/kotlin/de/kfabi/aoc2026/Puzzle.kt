package de.kfabi.de.kfabi.aoc2026


abstract class Puzzle(val day: Int) {
    abstract fun Input.part1() : Any?
    abstract fun Input.part2() : Any?
}