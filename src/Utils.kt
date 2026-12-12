import java.math.BigInteger
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.readText

/**
 * Reads lines from the given input txt file.
 */
fun readInput(name: String) = Path("src/$name.txt").readText().trim().lines()

/**
 * Converts string to md5 hash.
 */
fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')

/**
 * The cleaner shorthand for printing output.
 */
fun <T> T.println() = this.also { println(this) }

fun <T> List<T>.toPair() = this[0] to this[1]

fun <T, R> Pair<T, T>.map(f: (T) -> R) = f(first) to f(second)

fun <T> List<List<T>>.toPairOfLists() = map { it.toPair() }.unzip()

fun List<String>.toIntLists(regex: Regex = Regex("\\s+")) = map { it.split(regex).map(String::toInt) }
fun Iterable<String>.toIntLists(regex: Regex = Regex("\\s+")) = map { it.split(regex).map(String::toInt) }

fun List<String>.isInBounds(row: Int, col: Int): Boolean = row in this.indices && col in this[row].indices
fun List<String>.getNeighbors(row: Int, col: Int): List<Char> {
    val neighbors = mutableListOf<Char>()
    (-1..1).forEach { rowOffset ->
        (-1..1).forEach { colOffset ->
            if (!(rowOffset == 0 && colOffset == 0) && this.isInBounds(
                    row + rowOffset,
                    col + colOffset
                )
            ) neighbors.add(this[row + rowOffset][col + colOffset])
        }
    }
    return neighbors
}

fun List<String>.transpose(): List<String> {
    return (this[0].indices).map { i -> (this.indices).map { j -> this[j][i] }.toString() }
}

inline fun <T> Array<T>.indexOfPrevious(startIndex: Int, predicate: (T) -> Boolean): Int {
    for (index in startIndex downTo 0) {
        if (predicate(this[index]))
            return index
    }
    return -1
}

fun <T> List<T>.elementPairs(): Sequence<Pair<T, T>> = sequence {
    for (i in 0..<lastIndex) {
        for (j in i + 1..lastIndex) {
            yield(this@elementPairs[i] to this@elementPairs[j])
        }
    }
}

fun <T> Collection<T>.powerSet(): Set<Set<T>> = when {
    isEmpty() -> setOf(emptySet())
    else -> drop(1).powerSet().let { it + it.map { it + first() } }
}

fun <T> cartesianProduct(vararg lists: List<T>): Sequence<List<T>> =
    lists.fold(sequenceOf(listOf())) { acc, iterable ->
        acc.flatMap { existingCombination ->
            iterable.asSequence().map { element ->
                existingCombination + element
            }
        }
    }

class LazyMap<K, V>(private val compute: (K) -> V) {
    private val map = hashMapOf<K, V>()

    operator fun get(key: K) = map.getOrPut(key) { compute(key) }
}

fun Int.divisors() = (1..this / 2).filter { this % it == 0 }.toList()

fun gauss(n: Long) = n * (n + 1) / 2

val integers = generateSequence(0) { it + 1 }

typealias Point = Pair<Int, Int>

operator fun Point.plus(other: Point) = this.first + other.first to this.second + other.second

operator fun Point.minus(other: Point) = this.first - other.first to this.second - other.second

operator fun Point.times(scalar: Int) = this.first * scalar to this.second * scalar