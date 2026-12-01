fun main() {
    val name = "Advent of code - 2026"

    println("Hello, $name!")

    val test = DayOne().getTheMostCommonValues(3)
    val dayOneAnswer = DayOne().multipleValues(test)

    println("The calculation of the most common values is: $dayOneAnswer");
}

