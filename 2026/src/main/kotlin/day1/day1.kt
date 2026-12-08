package uk.co.veryhappythings.day1

import java.io.File
import kotlin.collections.reduce
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.round


fun part1() {
    val stream = File("src/main/resources/day1/input1.txt").inputStream()
    val counts = mutableMapOf<Int, Int>()
    stream.bufferedReader().forEachLine {
       counts[it.toInt()] = (counts[it.toInt()] ?: 0) + 1
    }
    val answer = counts
        .toList()
        .sortedByDescending { (_, value) -> value }
        .slice(0..2)
        .map {p -> p.first }
        .reduce { a, b -> a * b }
    println(answer)
}

fun part2() {
    val stream = File("src/main/resources/day1/input1.txt").inputStream()
    val counts = mutableMapOf<Int, Int>()
    stream.bufferedReader().forEachLine {
        counts[it.toInt()] = (counts[it.toInt()] ?: 0) + 1
    }
    val answer = counts
        .toList()
        .sortedBy { (_, value) -> value }
        .slice(0..2)
        .map {p -> p.first }
        .reduce { a, b -> a * b }
    println(answer)
}

fun main() {
    part1()
    part2()
}
