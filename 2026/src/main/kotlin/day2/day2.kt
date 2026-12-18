package uk.co.veryhappythings.day2

import java.io.File
import kotlin.math.floor

enum class Instruction { r, o, y, g, b, v }

/**
 * An implementation of Python's floored division - couldn't find this in Kotlin's stdlib. It's probably in there somewhere.
 * https://www.geeksforgeeks.org/c/modulus-on-negative-numbers/
 */
fun floorDiv(a: Int, b: Int): Int {
    return a - (b * floor((a.toDouble()/b.toDouble()))).toInt()
}

fun part1() {
    val stream = File("src/main/resources/day2/input2.txt").inputStream()
    val instructions = stream.bufferedReader().readLine().map {
        when (it.lowercaseChar()) {
            'r' -> Instruction.r
            'o' -> Instruction.o
            'y' -> Instruction.y
            'g' -> Instruction.g
            'b' -> Instruction.b
            'v' -> Instruction.v
            else -> throw IllegalArgumentException("Invalid Instruction: $it")
        }
    }
    println(instructions)

    var distance = 0
    var current = Instruction.r
    instructions.forEach {
        val pos = Instruction.entries.indexOf(current)
        val target = Instruction.entries.indexOf(it)
        if (pos == target) {
            distance += Instruction.entries.size
        } else {
            distance += floorDiv((target - pos), Instruction.entries.size)
        }
        current = it
    }
    println(distance)
}

fun part2() {

}

fun main() {
    part1()
    part2()
}