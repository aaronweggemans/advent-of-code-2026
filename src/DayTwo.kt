import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpHeaders

class DayTwo {
    val adventOfCodeUrl: String = "https://adventofcode.com/2026/day/2/input"

    suspend fun getAnswer(): Int {
        val instructions = loadList().trim()
        val rearrangedInstructions = rearrangeInstructions(instructions)
        return calculate(rearrangeInstructions(rearrangedInstructions))
    }

    fun rearrangeInstructions(instructions: String): String {
        var currentIndex = "r"
        var instructions = instructions // Make it possible to change the instructions string
        var rearrangedInstructions = ""

        while (instructions.isNotEmpty()) {
            if (instructions.contains(currentIndex)) {
                rearrangedInstructions += currentIndex
                instructions = instructions.replaceFirst(currentIndex, "")
            } else {
                // Lelijk maar het werkt! Ga maar later mooier maken
                if (currentIndex == "r") {
                    currentIndex = "v"
                } else if (currentIndex == "v") {
                    currentIndex = "b"
                } else if (currentIndex == "b") {
                    currentIndex = "g"
                } else if (currentIndex == "g") {
                    currentIndex = "y"
                } else if (currentIndex == "y") {
                    currentIndex = "o"
                } else if (currentIndex == "o") {
                    currentIndex = "r"
                }
            }
        }

        return rearrangedInstructions
    }

    /**
     * Stappenplan:
     * 1. Koppel elke positie aan een getal dat de volgorde ervan aangeeft.
     * 2. Verwerk de instructies één voor één. Elke instructie geeft de volgende doelpositie aan.
     * 3. Bereken per instructie het aantal stappen van de huidige positie naar de doelpositie:
     *    - Ligt de doelpositie verderop, tel dan het verschil tussen beide posities op.
     *    - Ligt de doelpositie eerder, tel dan de stappen tot het einde en vanaf het begin tot de doelpositie op.
     *    - Is de doelpositie gelijk aan de huidige positie, tel dan één volledige ronde op.
     * 4. Werk de huidige positie bij naar de doelpositie en herhaal dit voor de volgende instructie.
     */
    private fun calculate(instructions: String): Int {
        val positions = mutableMapOf("r" to 0, "o" to 1, "y" to 2, "g" to 3, "b" to 4, "v" to 5)

        val lengthOfMap = 6

        var answer = 0
        var currentPosition = "r"

        for (i in instructions.indices) {
            val targetPosition = instructions[i].toString()

            val currentPositionValue = positions.getValue(currentPosition)
            val targetValue = positions.getValue(targetPosition)

            if (currentPosition == targetPosition) {
                answer += lengthOfMap
            }

            if (currentPositionValue < targetValue) {
                answer += (targetValue - currentPositionValue)
            }

            if (currentPositionValue > targetValue) {
                answer += (targetValue - currentPositionValue + lengthOfMap)
            }

            currentPosition = targetPosition
        }

        return answer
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
