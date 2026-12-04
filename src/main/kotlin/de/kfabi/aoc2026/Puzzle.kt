package de.kfabi.de.kfabi.aoc2026


abstract class Puzzle(val day: Int) {
    abstract fun part1(input: List<String>) : Any?
    abstract fun part2(input: List<String>) : Any?
}