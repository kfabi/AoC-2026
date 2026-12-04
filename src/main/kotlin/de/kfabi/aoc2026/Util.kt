package de.kfabi.de.kfabi.aoc2026

typealias Input = List<String>

fun Input.ints() = map(String::toInt)

fun <T> identity(): (T) -> T = { it }

infix fun <T> T.cons(list: List<T>) = listOf(this) + list