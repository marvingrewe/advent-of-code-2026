import kotlin.time.measureTimedValue

fun main() {
    val day = "Day03"

    fun part1(input: List<String>): Number {
        var count = 0
        input.forEachIndexed { y, row ->
            row.forEachIndexed { x, pos ->
                if (pos == '#') {
                    row.substring(x).forEachIndexed { offset, spot ->
                        if (offset != 0 && spot == '#' && input.isInBounds(y + offset, x) && input.isInBounds(
                                y + offset, x + offset
                            ) && input[y + offset][x] == '#' && input[y + offset][x + offset] == '#'
                        ) {
                            count++
                        }
                    }
                }
            }
        }
        return count
    }

    fun part2(input: List<String>): Number {
        var count = 0
        input.forEachIndexed { y, row ->
            row.forEachIndexed { x, pos ->
                if (pos == '#') {
                    input.subList(y, input.size).forEachIndexed { offsetV, line ->
                        line.substring(x).forEachIndexed { offsetH, spot ->
                            if (offsetH != 0
                                && spot == '#'
                                && input.isInBounds(y + offsetH, x - offsetV)
                                && input.isInBounds(y + offsetH + offsetV, x + offsetH - offsetV)
                                && input[y + offsetH][x - offsetV] == '#'
                                && input[y + offsetH + offsetV][x + offsetH - offsetV] == '#'
                            ) {
                                count++
                            }
                        }
                    }
                }
            }
        }
        return count
    }

    val testInput = readInput(day + "_test")
    val input = readInput(day)

    measureTimedValue { part1(testInput) }.run { "Test 1 solved in $duration with result: $value, expected: 5" }.println()
    measureTimedValue { part2(testInput) }.run { "Test 2 solved in $duration with result: $value, expected: 6" }.println()
    measureTimedValue { part1(input) }.run { "Part 1 solved in $duration with result: $value" }.println()
    measureTimedValue { part2(input) }.run { "Part 2 solved in $duration with result: $value" }.println()
}