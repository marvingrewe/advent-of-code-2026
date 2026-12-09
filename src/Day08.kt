import kotlin.math.ceil
import kotlin.math.sqrt
import kotlin.time.measureTimedValue

fun main() {
    val day = "Day08"

    fun part1(input: List<String>): String {
        var letters = input.first().split(" ")[1]
        val start = input[1].split(" ")[2].toInt()
        val length = input[2].split(" ")[2].toInt()
        var iteration = 1
        while (letters.length < start + length) {
            letters += letters.substring(iteration - 1, iteration + iteration - 1).reversed()
            iteration++
        }
        return letters.substring(start - 1, start + length - 1)
    }

    fun part2(input: List<String>): String {
        val seed = input.first().split(" ")[1]
        val start = 100000000000000 + input[1].split(" ")[2].toLong()
        val length = input[2].split(" ")[2].toInt()

        fun letterAt(pos: Long): Char {
            return when {
                pos <= seed.length -> seed[(pos - 1).toInt()]
                else -> {
                    val cleanedPos = pos - seed.length
                    val iteration = ceil((sqrt((cleanedPos * 8 + 1).toDouble()) - 1) / 2).toLong()
                    val diff = cleanedPos - gauss(iteration)
                    val previousPos = iteration - diff
                    letterAt(previousPos)
                }
            }
        }

        return (start..<start + length).map { letterAt(it) }.joinToString("")
    }

    val testInput = readInput(day + "_test")
    val input = readInput(day)

    measureTimedValue { part1(testInput) }.run { "Test 1 solved in $duration with result: $value, expected: dceacbed" }.println()
    measureTimedValue { part2(testInput) }.run { "Test 2 solved in $duration with result: $value, expected: edebcaac" }.println()
    measureTimedValue { part1(input) }.run { "Part 1 solved in $duration with result: $value" }.println()
    measureTimedValue { part2(input) }.run { "Part 2 solved in $duration with result: $value" }.println()
}