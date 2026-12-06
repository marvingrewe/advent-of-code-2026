import kotlin.time.measureTimedValue

fun main() {
    val day = "Day02"

    val colours = mapOf(
        'r' to 6,
        'o' to 1,
        'y' to 2,
        'g' to 3,
        'b' to 4,
        'v' to 5
    )

    fun part1(input: List<String>): Number {
        return ("r" + input.first()).zipWithNext().sumOf { (a, b) ->
            val distance = ((colours[b]!! - colours[a]!! + 6) % 6)
            return@sumOf if (distance != 0) {
                distance
            } else {
                6
            }
        }
    }

    fun part2(input: List<String>): Number {
        return ("r" + input.first().toList().sortedByDescending { colours[it]!! }.joinToString("")).zipWithNext()
            .sumOf { (a, b) ->
                val distance = ((colours[b]!! - colours[a]!! + 6) % 6)
                return@sumOf if (distance != 0) {
                    distance
                } else {
                    6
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