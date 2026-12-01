import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*

class DayOne {
    val adventOfCodeUrl: String = "https://adventofcode.com/2026/day/1/input"

    enum class Part { PART_ONE, PART_TWO }

    /**
     * Performs a request to the Advent of Code website to get the input list, finds the most common values and multiplies them together.
     * Then gets the amount of most common wanted common values specified in the parameter.
     * Then calculates the multiplication of those values and returns the result.
     */
    suspend fun getAnswer(amount: Int, part: Part): Int {
        val list = loadList().trim().lines().map { it.trim().toInt() }

        return multipleValues( when (part) {
            Part.PART_ONE -> {
                findTheMostCommonValues(amount, list)
            }

            Part.PART_TWO -> {
                findTheLeastCommonValues(amount, list)
            }
        })
    }

    /**
     * This function will return the most common values from the input list and multiply them together.
     */
    private fun findTheMostCommonValues(amount: Int, list: List<Int>): ArrayList<Int> {
        val countList = ArrayList<Int>()
        val frequencyCounter = createFrequencyCounter(list)

        repeat (amount) {
            val currentBiggestNumber = frequencyCounter.maxBy { it.value }.key
            countList.add(currentBiggestNumber.toInt())
            frequencyCounter.remove(currentBiggestNumber)
        }

        return countList
    }

    /**
     * This function will return the least common values from the input list and multiply them together.
     */
    private fun findTheLeastCommonValues(amount: Int, list: List<Int>): ArrayList<Int> {
        val countList = ArrayList<Int>()
        val frequencyCounter = createFrequencyCounter(list)

        repeat (amount) {
            val currentBiggestNumber = frequencyCounter.minBy { it.value }.key
            countList.add(currentBiggestNumber.toInt())
            frequencyCounter.remove(currentBiggestNumber)
        }

        return countList
    }

    private fun createFrequencyCounter(list: List<Int>): MutableMap<String, Int> {
        val frequencyCounter = mutableMapOf<String, Int>()

        for (item in list) {
            if (frequencyCounter[item.toString()] != null) {
                frequencyCounter[item.toString()] = frequencyCounter[item.toString()]!! + 1
            } else {
                frequencyCounter[item.toString()] = 1
            }
        }

        return frequencyCounter
    }

    /**
     * This function will multiply all the values in the list together and return the result.
     */
    private fun multipleValues(list: List<Int>): Int {
        var result = 1

        for (i in list) {
            result = result * i
        }

        return result
    }

    /**
     * This function will load the input list from the Advent of Code website using the session cookie.
     */
    private suspend fun loadList(): String {
        val session = System.getenv("AOC_SESSION") ?: error("AOC_SESSION is niet ingesteld")

        val client = HttpClient(CIO)
        val response = client.get(adventOfCodeUrl) {
            header(HttpHeaders.Cookie, "session=$session")
        }

        println("Performing request to $adventOfCodeUrl")

        return response.bodyAsText()
    }
}
