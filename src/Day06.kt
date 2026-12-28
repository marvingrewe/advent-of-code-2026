import kotlin.math.sqrt
import kotlin.time.measureTimedValue

fun main() {
    val day = "Day06"

    fun untangle(
        input: List<String>,
        lights: HashMap<String, List<String>>
    ): Array<Array<String>> {
        input.forEach { line ->
            line.split("-").let { strings ->
                val connections = strings[1].split(",")
                val light = strings.first()
                lights.merge(light, connections) { a, b -> a + b }
                connections.forEach { connection ->
                    lights.merge(connection, listOf(light)) { a, b -> a + b }
                }
            }
        }
        val sideLength = sqrt(lights.size.toDouble()).toInt()
        val field = Array(sideLength) { Array(sideLength) { "" } }
        val alreadyPlaced = mutableSetOf<String>()

        (0..<sideLength).forEach { y ->
            (0..<sideLength).forEach { x ->
                when {
                    x == 0 && y == 0 -> {
                        field[y][x] = lights.firstNotNullOf { if (it.value.size == 2) it.key else null }
                        alreadyPlaced.add(field[y][x])
                    }

                    x == field.lastIndex -> {
                        val connections = lights[field[y][x - 1]]!!
                        field[y][x] =
                            connections.firstNotNullOf { if (lights[it]!!.size == connections.size - 1) it else null }
                        alreadyPlaced.add(field[y][x])
                    }

                    x == 0 && y == field.lastIndex -> {
                        val connections = lights[field[y - 1][x]]!!
                        field[y][x] =
                            connections.firstNotNullOf { if (lights[it]!!.size == 2 && !alreadyPlaced.contains(it)) it else null }
                        alreadyPlaced.add(field[y][x])
                    }

                    y == 0 || y == field.lastIndex -> {
                        val connections = lights[field[y][x - 1]]!!
                        field[y][x] =
                            connections.firstNotNullOf { if (lights[it]!!.size == 3 && !alreadyPlaced.contains(it)) it else null }
                        alreadyPlaced.add(field[y][x])
                    }

                    x == 0 -> {
                        val connections = lights[field[y - 1][x]]!!
                        field[y][x] =
                            connections.firstNotNullOf { if (lights[it]!!.size == 3 && !alreadyPlaced.contains(it)) it else null }
                        alreadyPlaced.add(field[y][x])
                    }

                    else -> {
                        val connections = lights[field[y][x - 1]]!!
                        field[y][x] =
                            connections.firstNotNullOf {
                                if (lights[it]!!.size == 4 && lights[field[y - 1][x]]!!.contains(
                                        it
                                    ) && !alreadyPlaced.contains(it)
                                ) it else null
                            }
                        alreadyPlaced.add(field[y][x])
                    }
                }
            }
        }
        return field
    }

    fun part1(input: List<String>): String {
        val lights = hashMapOf<String, List<String>>()
        val field = untangle(input, lights)
        val sideLength = field.size

        return field[sideLength / 2][sideLength / 2]
    }

    fun part2(input: List<String>): String {
        val lights = hashMapOf<String, List<String>>()
        val field = untangle(input, lights)

        field.withIndex().forEach { line -> line.value.withIndex().forEach { if (it.value matches Regex("[123]|2026")) println("index of ${it.value} is ${it.index},${line.index}") } }

        return "help me"
    }

    val testInput = readInput(day + "_test")
    val input = readInput(day)

    measureTimedValue { part1(testInput) }.run { "Test 1 solved in $duration with result: $value, expected: 6" }.println()
//    measureTimedValue { part2(testInput) }.run { "Test 2 solved in $duration with result: $value, expected: " }.println()
    measureTimedValue { part1(input) }.run { "Part 1 solved in $duration with result: $value" }.println()
    measureTimedValue { part2(input) }.run { "Part 2 solved in $duration with result: $value" }.println()
}