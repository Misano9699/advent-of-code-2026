fun main() {

    fun withinGrid(point: Point, grid: List<List<Char>>) =
        point.x in grid[0].indices && point.y in grid.indices

    fun containsHash(point: Point, grid: List<List<Char>>) =
        grid[point.y][point.x] == '#'

    fun checkOtherPointsPart1(point1: Point, point2: Point, grid: List<List<Char>>): Boolean {
        val deltaX = point2.x - point1.x
        val deltaY = point2.y - point1.y
        val point3 = Point(point1.x + deltaY, point1.y + deltaX)
        val point4 = Point(point2.x + deltaY, point2.y - deltaX)
        return withinGrid(point3, grid)
                && withinGrid(point4, grid)
                && containsHash(point3, grid)
                && containsHash(point4, grid)
    }

    fun checkSquares(point1: Point, grid: List<List<Char>>): Int {
        var counter = 0
        (point1.y + 1 until grid.size).forEach { y2 ->
            val point2 = Point(point1.x, y2)
            if (containsHash(point2, grid)
                && checkOtherPointsPart1(point1, Point(point1.x, y2), grid)
            ) {
                counter++
            }
        }
        return counter;
    }

     fun part1(input: List<String>): Int {
        val grid = toCharMatrix(input)
        var counter = 0
        grid.forEachIndexed { y, row ->
            row.forEachIndexed { x, char ->
                if (char == '#') {
                    counter += checkSquares(Point(x, y), grid)
                }
            }
        }
        return counter
    }

    fun checkOtherPointsPart2(point1: Point, point2: Point, grid: List<List<Char>>): Boolean {
        val deltaX = point2.x - point1.x
        val deltaY = point2.y - point1.y
        val point3 = Point(point1.x - deltaY, point1.y + deltaX)
        val point4 = Point(point2.x - deltaY, point2.y + deltaX)
        return withinGrid(point3, grid)
                && withinGrid(point4, grid)
                && containsHash(point3, grid)
                && containsHash(point4, grid)
    }

    fun checkRotatedSquares(point1: Point, grid: List<List<Char>>): Int {
        var counter = 0
        val sizeX = grid[0].size;
        val sizeY = grid.size;
        (point1.y + 1 until sizeY).forEach { y2 ->
            (point1.x until sizeX).forEach { x2 ->
                val point2 = Point(x2, y2)
                if (containsHash(point2, grid) && checkOtherPointsPart2(point1, point2, grid)) {
                    counter++
                }
            }
        }
        return counter;
    }

    fun part2(input: List<String>): Int {
        val grid = toCharMatrix(input)
        var counter = 0
        grid.forEachIndexed { y, row ->
            row.forEachIndexed { x, char ->
                if (char == '#') {
                    counter += checkRotatedSquares(Point(x, y), grid)
                }
            }
        }
        return counter
    }

    // test if implementation meets criteria from the description, like:
    val testInput1_1 = readInput("input/day3/Day03_test1_1")
    val testInput1_2 = readInput("input/day3/Day03_test1_2")
    val testInput1_3 = readInput("input/day3/Day03_test1_3")
    val testInput1_4 = readInput("input/day3/Day03_test1_4")
    val testInput1_5 = readInput("input/day3/Day03_test1_5")
    val testInput1_6 = readInput("input/day3/Day03_test1_6")
    val testInput1_7 = readInput("input/day3/Day03_test1_7")
    val testInput1_8 = readInput("input/day3/Day03_test1_8")
    val testInput1_9 = readInput("input/day3/Day03_test1_9")
    val testInput1_10 = readInput("input/day3/Day03_test1_10")
    val input = readInput("input/day3/Day03")

    println("---- PART 1 ----")
    check(part1(testInput1_1).also { println("Answer test1 input part1: $it") } == 1)
    check(part1(testInput1_2).also { println("Answer test2 input part1: $it") } == 1)
    check(part1(testInput1_3).also { println("Answer test3 input part1: $it") } == 1)
    check(part1(testInput1_4).also { println("Answer test4 input part1: $it") } == 1)
    check(part1(testInput1_5).also { println("Answer test5 input part1: $it") } == 2)
    check(part1(testInput1_6).also { println("Answer test6 input part1: $it") } == 2)
    check(part1(testInput1_7).also { println("Answer test7 input part1: $it") } == 2)
    check(part1(testInput1_8).also { println("Answer test8 input part1: $it") } == 2)
    check(part1(testInput1_9).also { println("Answer test9 input part1: $it") } == 5)
    check(part1(testInput1_10).also { println("Answer test10 input part1: $it") } == 30)
    println("Answer part1: " + part1(input))

    val testInput2_1 = readInput("input/day3/Day03_test2_1")
    val testInput2_2 = readInput("input/day3/Day03_test2_2")
    val testInput2_3 = readInput("input/day3/Day03_test2_3")
    val testInput2_4 = readInput("input/day3/Day03_test2_4")
    val testInput2_5 = readInput("input/day3/Day03_test2_5")
    val testInput2_6 = readInput("input/day3/Day03_test2_6")
    val testInput2_7 = readInput("input/day3/Day03_test2_7")
    val testInput2_8 = readInput("input/day3/Day03_test2_8")

    println("---- PART 2 ----")
    check(part2(testInput2_1).also { println("Answer test1 input part2: $it") } == 1)
    check(part2(testInput2_2).also { println("Answer test2 input part2: $it") } == 1)
    check(part2(testInput2_3).also { println("Answer test3 input part2: $it") } == 1)
    check(part2(testInput2_4).also { println("Answer test4 input part2: $it") } == 1)
    check(part2(testInput2_5).also { println("Answer test5 input part2: $it") } == 6)
    check(part2(testInput2_6).also { println("Answer test6 input part2: $it") } == 6)
    check(part2(testInput2_7).also { println("Answer test7 input part2: $it") } == 5)
    check(part2(testInput2_8).also { println("Answer test8 input part2: $it") } == 196)
    println("Answer part2: " + part2(input))
}

