package uk.co.veryhappythings.day3

import uk.co.veryhappythings.common.printGrid
import uk.co.veryhappythings.common.readGrid

fun part1() {
    val grid = readGrid("src/main/resources/day3/input1.txt")

    var squares = 0
    grid.forEachIndexed { y, row ->
        row.forEachIndexed { x, cell ->
            if (cell == '#') {
                println("Tree: " + x + " " + y)
                // This is the first tree - now go through the remaining row and see if we can find the next corner
                for (x2 in x+1..row.size-1) {
                    if (grid[y][x2] == '#') {
                        println("Tree2: " + x2 + " " + y)
                        // We've found the 2nd tree, which means we know the dimensions of the square
                        val sideLength = x2-x
                        println("SideLength: " + sideLength)
                        // Check bottom left
                        if (grid.size > y + sideLength && grid[y+sideLength][x] == '#') {
                            println("Tree3: " + x + " " + (y + sideLength))
                            // Check bottom right
                            if (grid[y+sideLength][x2] == '#') {
                                println("Tree4: " + x2 + " " +(y + sideLength))
                                squares++
                            }
                        }
                    }
                }
            }
        }
    }
    println(squares)
}

fun part2() {

}

fun main() {
    part1()
    part2()
}