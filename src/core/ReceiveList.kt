package core

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpHeaders

class ReceiveList {
    /**
     * This function will load the input list from the Advent of Code website using the session cookie.
     */
    suspend fun receiveList(day: String): String {
        val adventOfCodeUrl = "https://adventofcode.com/2026/day/$day/input"

        val session = System.getenv("AOC_SESSION") ?: error("AOC_SESSION is niet ingesteld")

        val client = HttpClient(CIO)
        val response = client.get(adventOfCodeUrl) {
            header(HttpHeaders.Cookie, "session=$session")
        }

        println("Performing request to $adventOfCodeUrl")

        return response.bodyAsText()
    }
}
