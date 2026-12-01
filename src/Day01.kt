import kotlin.time.measureTimedValue

fun main() {
    val day = "Day01"

    fun part1(input: List<String>): Number {
        return input.groupingBy { it }.eachCount().entries.sortedByDescending { it.value }.take(3)
            .fold(1) { acc, e -> acc * e.key.toInt() }
    }

    fun part2(input: List<String>): Number {
        return input.groupingBy { it }.eachCount().entries.sortedBy { it.value }.take(3)
            .fold(1) { acc, e -> acc * e.key.toInt() }
    }

    val testInput = readInput(day + "_test")
    val input = readInput(day)

    measureTimedValue { part1(testInput) }.run { "Test 1 solved in $duration with result: $value, expected: 186276" }.println()
    measureTimedValue { part2(testInput) }.run { "Test 2 solved in $duration with result: $value, expected: 193050" }.println()
    measureTimedValue { part1(input) }.run { "Part 1 solved in $duration with result: $value" }.println()
    measureTimedValue { part2(input) }.run { "Part 2 solved in $duration with result: $value" }.println()
}