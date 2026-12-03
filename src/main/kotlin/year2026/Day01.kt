package year2026

import java.io.File
import java.math.BigInteger

fun main() {

    fun part1() {
        val ids: List<Int> = File("src/main/resources/year2026/day1_input.txt").bufferedReader()
            .readLines()
            .map { it.toInt() }
        val mostFrequentIds: List<Int> = ids.groupingBy { it }
            .eachCount()
            .entries.sortedByDescending { it.value }
            .map { it.key }
            .take(3)
        val result: BigInteger = mostFrequentIds.fold(BigInteger.ONE)
        { acc, i -> acc.multiply(BigInteger.valueOf(i.toLong())) }
        println(result)
    }

    fun part2() {
        val ids: List<Int> = File("src/main/resources/year2026/day1_input.txt").bufferedReader()
            .readLines()
            .map { it.toInt() }
        val mostFrequentIds: List<Int> = ids.groupingBy { it }
            .eachCount()
            .entries.sortedBy { it.value }
            .map { it.key }
            .take(3)
        val result: BigInteger = mostFrequentIds.fold(BigInteger.ONE)
        { acc, i -> acc.multiply(BigInteger.valueOf(i.toLong())) }
        println(result)

    }

    part1()
    part2()
}