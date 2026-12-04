package de.kfabi.de.kfabi.aoc2026

object Day2 : Puzzle(2) {
    val waypointPattern = "roygbv"
    val distances = waypointPattern.flatMapIndexed { i1, c1 ->
        waypointPattern.mapIndexed { i2, c2 ->
            (c1 to c2) to when {
                i1 < i2 -> i2 - i1
                i1 > i2 -> waypointPattern.length - i1 + i2
                else -> waypointPattern.length
            }
        }
    }.toMap()

    override fun Input.part1(): Any = ('r' cons first().toList())
        .zipWithNext()
        .sumOf { distances[it]!! }

    val sortOrder = "rvbgyo".let { ordered ->
        ordered.associateWith { ordered.indexOf(it) }
    }

    override fun Input.part2(): Any = ('r' cons first().toList().sortedBy { sortOrder[it]!! })
        .zipWithNext()
        .sumOf { distances[it]!! }

}