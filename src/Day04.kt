import kotlin.time.measureTimedValue

fun main() {
    val day = "Day04"

    fun String.fitsWildcards(barcode: String): Boolean =
        barcode.withIndex().all { it.value == '?' || it.value == this[it.index % this.length] }

    fun String.expandWildcards(barcode: String): String =
        barcode.substring(0, this.length).mapIndexed { index, ch ->
            if (ch == '?') {
                barcode.withIndex().firstOrNull { it.value != '?' && it.index % this.length == index }?.value ?: 'r'
            } else {
                ch
            }
        }.joinToString("")

    fun part1(input: List<String>): Number {
        return input.sumOf { line ->
            (1..line.length).first { length ->
                line.substring(0, length).expandWildcards(line).fitsWildcards(line)
            }
        }
    }

    fun part2(input: List<String>): Number {
        return input.joinToString("").let {
            (1..it.length).first { length ->
                it.substring(0, length).expandWildcards(it).fitsWildcards(it)
            }
        }

    }

    val testInput = readInput(day + "_test")
    val input = readInput(day)

    measureTimedValue { part1(testInput) }.run { "Test 1 solved in $duration with result: $value, expected: 16" }.println()
    measureTimedValue { part2(testInput) }.run { "Test 2 solved in $duration with result: $value, expected: " }.println()
    measureTimedValue { part1(input) }.run { "Part 1 solved in $duration with result: $value" }.println()
    measureTimedValue { part2(input) }.run { "Part 2 solved in $duration with result: $value" }.println()
}