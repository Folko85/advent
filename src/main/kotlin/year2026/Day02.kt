package year2026

import java.io.File

typealias RainbowMapping = Map<Char, Int>

fun main() {

    val mapping: RainbowMapping = mapOf('r' to 1, 'o' to 2, 'y' to 3, 'g' to 4, 'b' to 5, 'v' to 6)

    fun findPath(previousValue: Int, nextValue: Int): Int {
        return if (nextValue == previousValue) {
            6
        } else if (nextValue > previousValue) {
            nextValue - previousValue
        } else {
            6 - previousValue + nextValue
        }
    }


    fun part1() {

        val program: CharArray = File("src/main/resources/year2026/day2_input.txt").bufferedReader()
            .readLine()
            .toCharArray()

        var result = 0
        var previousSymbol = 'r'
        for (i in program.indices) {
            val nextSymbol = program[i]
            val previousValue = mapping[previousSymbol]!!
            val nextValue = mapping[nextSymbol]!!
            result += findPath(previousValue, nextValue)
            previousSymbol = nextSymbol
        }
        println(result)
    }

    fun part2() {
        val oldProgram: List<Char> = File("src/main/resources/year2026/day2_input.txt").bufferedReader()
            .readLine()
            .toCharArray().toList()

        val groupedChars: Map<Char, Int> = oldProgram.groupingBy { it }.eachCount()

        val newProgram = "r".repeat(groupedChars['r'] ?: 0) +
                "v".repeat(groupedChars['v'] ?: 0) +
                "b".repeat(groupedChars['b'] ?: 0) +
                "g".repeat(groupedChars['g'] ?: 0) +
                "y".repeat(groupedChars['y'] ?: 0) +
                "o".repeat(groupedChars['o'] ?: 0)

        var result = 0
        var previousSymbol = 'r'
        for (i in newProgram.indices) {
            val nextSymbol = newProgram[i]
            val previousValue = mapping[previousSymbol]!!
            val nextValue = mapping[nextSymbol]!!
            result += findPath(previousValue, nextValue)
            previousSymbol = nextSymbol
        }
        println(result)

    }

    part1()
    part2()
}