fun main() {

    fun part1(input: List<String>): Long {
        return input.map { s -> s.toLong() }
            .groupingBy { it  }
            .eachCount()
            .toList()
            .sortedByDescending { it.second }
            .take(3)
            .map { pair -> pair.first }
            .reduce { acc, lng -> acc * lng }
    }

    fun part2(input: List<String>): Long {
        return input.map { s -> s.toLong() }
            .groupingBy { it  }
            .eachCount()
            .toList()
            .sortedByDescending { it.second }
            .reversed()
            .take(3)
            .map { pair -> pair.first }
            .reduce { acc, lng -> acc * lng }
    }

    // test if implementation meets criteria from the description, like:
    val testInput = readInput("input/day1/Day01_test")
    val input = readInput("input/day1/Day01")

    println("---- PART 1 ----")
    check(part1(testInput).also { println("Answer test input part1: $it") } == 186276L)
    println("Answer part1: " + part1(input))

    println("---- PART 2 ----")
    check(part2(testInput).also { println("Answer test input part2: $it") } == 193050L)
    println("Answer part2: " + part2(input))
}
