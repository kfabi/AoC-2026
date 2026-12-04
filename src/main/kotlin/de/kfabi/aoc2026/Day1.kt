package de.kfabi.de.kfabi.aoc2026

object Day1 : Puzzle(1) {
    override fun Input.part1() = solution()
        .reversed()
        .take(3)
        .map { it.first }
        .reduce { a, b -> a * b }

    override fun Input.part2() = solution()
        .take(3)
        .map { it.first }
        .reduce { a, b -> a * b }

    fun Input.solution() = ints()
        .groupingBy(identity())
        .eachCount()
        .toList()
        .sortedBy { it.second }
}