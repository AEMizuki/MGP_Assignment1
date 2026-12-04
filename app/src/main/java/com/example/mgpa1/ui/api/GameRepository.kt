package com.example.mgpa1.ui.api

import com.example.mgpa1.ui.datamodel.Game
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

class HttpStatusException(val statusCode: Int) :
    IOException("HTTP $statusCode") // throw non 2xx aka errors


class GameRepository {

    suspend fun fetchGames(): GamesResponse = withContext(Dispatchers.IO) {
        val body = fetchResponse()

        val json = JSONObject(body) // parses string into object

        GamesResponse(
            featured = json.optJSONArray("featured").toGames(),
            popular = json.optJSONArray("popular").toGames(),
            recent = json.optJSONArray("recent").toGames()
        )
    }

    private fun fetchResponse(): String { // get the json string from the api
        val connection = (URL(GAMES_URL).openConnection() as HttpURLConnection)

        return try {
            connection.apply {
                requestMethod = "GET"
                connectTimeout = 10_000
                readTimeout = 10_000
                setRequestProperty("Accept", "application/json")
            }

            val status = connection.responseCode

            if (status !in 200..299) {
                throw HttpStatusException(status)
            }

            connection.inputStream
                .bufferedReader(Charsets.UTF_8)
                .use { it.readText() }

        } finally {
            connection.disconnect()
        }
    }

    private fun JSONArray?.toGames(): List<Game> { // loop through the json and call toGame for each game
        if (this == null) return emptyList()

        return buildList {
            for (index in 0 until length()) {
                val item = optJSONObject(index) ?: continue
                add(item.toGame())
            }
        }
    }

    private fun JSONObject.toGame() = Game( // stores game information into game data class
        id = optInt("id"),
        title = optString("title"),
        genre = optString("genre"),
        rating = optDouble("rating", 0.0),
        price = optString("price"),
        description = optString("description"),
        iconUrl = optString("iconUrl"),
        imageUrls = optJSONArray("imageUrls").toStringList()
    )

    private fun JSONArray?.toStringList(): List<String> { // convert the array of image urls into a string list
        if (this == null) return emptyList()

        return buildList {
            for (index in 0 until length()) {
                add(optString(index))
            }
        } // build a list looping through every array index and adding the contents to string
    }

    companion object {
        private const val GAMES_URL = "https://xkj88o.mockapi.dog/"
    }
}
