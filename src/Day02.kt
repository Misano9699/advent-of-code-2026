import kotlin.math.abs

fun main() {

    val waypoints = "roygbv"
    val maxLength = 6

    fun distance(start: Char, end: Char) : Int {
        var length = 0
        val pos1 = waypoints.indexOf(start)
        val pos2 = waypoints.indexOf(end)
        if (pos2 <= pos1) {
            length = maxLength
        }
        return abs(pos2 - pos1 + length)
    }

    fun part1(input: List<String>): Int {
        var currentPos = 'r'
        var distance = 0
        input[0].forEach { nextPos ->
            distance += distance(currentPos, nextPos)
            currentPos = nextPos
        }
        return distance
    }

    fun greatestDistance(currentWaypoint: Char, instructions: Map<Char, Int>): Pair<Char, Int> {
        var maxDistance = 0
        var nextWaypoint = currentWaypoint
        instructions.forEach { (instruction, _) ->
            val distance = distance(currentWaypoint,instruction )
            if (distance > maxDistance) {
                nextWaypoint = instruction
                maxDistance = distance
            }
        }
        return Pair(nextWaypoint, maxDistance)
    }

    fun part2(input: List<String>): Int {
        val instructions = input[0].map { it }.groupingBy { it }.eachCount().toMutableMap()
        var currentWaypoint = 'r'
        var totalDistance = 0
        while (instructions.isNotEmpty()) {
            val instructionWithDistance = greatestDistance(currentWaypoint, instructions)
            totalDistance += instructionWithDistance.second + (maxLength * (instructions[instructionWithDistance.first]!!-1))
            instructions.remove(instructionWithDistance.first)
            currentWaypoint = instructionWithDistance.first
        }
        return totalDistance
    }

    // test if implementation meets criteria from the description, like:
    val testInput1 = readInput("input/day2/Day02_test1")
    val testInput1_1 = readInput("input/day2/Day02_test1_1")
    val testInput1_2 = readInput("input/day2/Day02_test1_2")
    val testInput1_3 = readInput("input/day2/Day02_test1_3")
    val input = readInput("input/day2/Day02")

    println("---- PART 1 ----")
    check(part1(testInput1).also { println("Answer test input part1: $it") } == 16)
    check(part1(testInput1_1).also { println("Answer test input part1: $it") } == 11)
    check(part1(testInput1_2).also { println("Answer test input part1: $it") } == 30)
    check(part1(testInput1_3).also { println("Answer test input part1: $it") } == 35)
    println("Answer part1: " + part1(input))

    val testInput2 = readInput("input/day2/Day02_test2")
    val testInput2_1 = readInput("input/day2/Day02_test2_1")
    val testInput2_2 = readInput("input/day2/Day02_test2_2")
    val testInput2_3 = readInput("input/day2/Day02_test2_3")

    println("---- PART 2 ----")
    check(part2(testInput2).also { println("Answer test input part2: $it") } == 32)
    check(part2(testInput2_1).also { println("Answer test input part2: $it") } == 33)
    check(part2(testInput2_2).also { println("Answer test input part2: $it") } == 55)
    check(part2(testInput2_3).also { println("Answer test input part2: $it") } == 103)
    println("Answer part2: " + part2(input))
}

