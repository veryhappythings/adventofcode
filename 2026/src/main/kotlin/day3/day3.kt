package uk.co.veryhappythings.day3

import uk.co.veryhappythings.common.Vec2
import uk.co.veryhappythings.common.printGrid
import uk.co.veryhappythings.common.readGrid

fun part1() {
    val grid = readGrid("src/main/resources/day3/input1.txt")

    var squares = 0
    grid.forEachIndexed { y, row ->
        row.forEachIndexed { x, cell ->
            if (cell == '#') {
                //println("Tree: " + x + " " + y)
                // This is the first tree - now go through the remaining row and see if we can find the next corner
                for (x2 in x+1..row.size-1) {
                    if (grid[y][x2] == '#') {
                        //println("Tree2: " + x2 + " " + y)
                        // We've found the 2nd tree, which means we know the dimensions of the square
                        val sideLength = x2-x
                        //println("SideLength: " + sideLength)
                        // Check bottom left
                        if (grid.size > y + sideLength && grid[y+sideLength][x] == '#') {
                            //println("Tree3: " + x + " " + (y + sideLength))
                            // Check bottom right
                            if (grid[y+sideLength][x2] == '#') {
                                //println("Tree4: " + x2 + " " +(y + sideLength))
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
    val grid = readGrid("src/main/resources/day3/input1.txt")

    var squares = 0
    grid.forEachIndexed { y, row ->
        row.forEachIndexed { x, cell ->
            if (cell == '#') {
                println("Tree: " + x + " " + y)
                for (y2 in y..grid.size-1) {
                    for (x2 in x + 1..row.size - 1) {
                        if (grid[y2][x2] == '#') {
                            println("Tree2: " + x2 + " " + y2)
                            // We've found the 2nd tree, which means we know the dimensions of the square
                            val sideLength = Vec2((x2 - x), (y2 - y))
                            println("SideLength: " + sideLength)
                            // Check bottom left
                            // Rotate the side vector to find the bottom left
                            val rotated = sideLength.rotated(90.0)
                            println("Bottom left should be at " + (x + rotated.x) + " " + (y + rotated.y))
                            // Massive inbounds check followed by check for tree
                            if (0 <= y + rotated.y && y + rotated.y < grid.size &&
                                    grid[0].size > x + rotated.x && x + rotated.x >= 0 &&
                                    0 <= y2 + rotated.y && y2 + rotated.y < grid.size &&
                                    grid[0].size > x2 + rotated.x && x2 + rotated.x >= 0 &&
                                    grid[y + rotated.y][x + rotated.x] == '#') {
                                println("Tree3: " + (x + rotated.x) + " " + (y + rotated.y))
                                // Check bottom right
                                if (grid[y2 + rotated.y][x2 + rotated.x] == '#') {
                                    println("Tree4: " + (x2 + rotated.x) + " " + (y2 + rotated.y))
                                    squares++
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    println(squares)
}

fun main() {
    part1()
    part2()
}