import kotlin.time.measureTimedValue

fun main() {
    val day = "Day05"

    val appendRegex = "\\[([0-9+]+)]".toRegex()
    val multiRegex = "\\[\\*([0-9]+)]".toRegex()
    val divRegex = "\\[/([0-9]+)]".toRegex()
    val replaceRegex = "\\[([0-9]+)->([0-9]+)]".toRegex()

    fun String.buttonFunction(button: String): String =
        when {
            appendRegex.matches(button) ->
                if (this == "0")
                    appendRegex.find(button)?.groupValues[1].toString()
                else
                    this + appendRegex.find(button)?.groupValues[1]

            multiRegex.matches(button) ->
                (this.toInt() * multiRegex.find(button)?.groupValues[1]!!.toInt()).toString()

            divRegex.matches(button) ->
                (this.toInt() / divRegex.find(button)?.groupValues[1]!!.toInt()).toString()

            replaceRegex.matches(button) ->
                replaceRegex.find(button)?.groupValues!!.let {
                    this.replace(
                        it[1],
                        it[2],
                        true
                    )
                }

            button == "[oct]" -> this.toInt().toString(8)
            button == "[bksp]" -> if (this.length == 1) "0" else this.dropLast(1)
            else -> this
        }

    fun part1(input: List<String>): Number {
        val buttons = input.first().split(" ").toList()
        val variations = cartesianProduct(buttons, buttons, buttons)
        return variations.map {
            it.fold("0") { acc, value ->
                acc.buttonFunction(value)
            }.toInt()
        }.toSet().sum()
    }

    fun part2(input: List<String>): Number {
        val buttons = input.first().split(" ").toList()

        val validNumbers = mutableSetOf("0")
        val queue = ArrayDeque<String>()
        queue.addLast("0")

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            buttons.forEach { button ->
                val newValue = current.buttonFunction(button)
                if (newValue.length <= 4 && !validNumbers.contains(newValue)) {
                    validNumbers.add(newValue)
                    queue.addLast(newValue)
                }
            }
        }

        return validNumbers.sumOf { it.toInt() }
    }

    val testInput = readInput(day + "_test")
    val input = readInput(day)

    measureTimedValue { part1(testInput) }.run { "Test 1 solved in $duration with result: $value, expected: 4268" }.println()
    measureTimedValue { part2(testInput) }.run { "Test 2 solved in $duration with result: $value, expected: 35332647" }.println()
    measureTimedValue { part1(input) }.run { "Part 1 solved in $duration with result: $value" }.println()
    measureTimedValue { part2(input) }.run { "Part 2 solved in $duration with result: $value" }.println()
}