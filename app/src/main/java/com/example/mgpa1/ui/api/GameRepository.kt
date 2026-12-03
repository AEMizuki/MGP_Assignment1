package com.example.mgpa1.ui.api

import com.example.mgpa1.ui.datamodel.Game
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

class HttpStatusException(val statusCode: Int) : IOException("HTTP $statusCode")

class GameRepository {
    suspend fun fetchGames(): GamesResponse = withContext(Dispatchers.IO) {
        val connection = (URL(GAMES_URL).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 10_000
            readTimeout = 10_000
            setRequestProperty("Accept", "application/json")
        }

        try {
            val status = connection.responseCode
            if (status !in 200..299) {
                throw HttpStatusException(status)
            }

            val body = connection.inputStream
                .bufferedReader(Charsets.UTF_8)
                .use { it.readText() }

            val json = JSONObject(body)

            GamesResponse(
                featured = json.optJSONArray("featured").toGames(),
                popular = json.optJSONArray("popular").toGames(),
                recent = json.optJSONArray("recent").toGames()
            )
        } finally {
            connection.disconnect()
        }
    }

    private fun JSONArray?.toGames(): List<Game> {
        if (this == null) return emptyList()

        return buildList {
            for (index in 0 until length()) {
                val item = optJSONObject(index) ?: continue
                add(item.toGame())
            }
        }
    }

    private fun JSONObject.toGame(): Game {
        return Game(
            id = optInt("id"),
            title = optString("title"),
            genre = optString("genre"),
            rating = optDouble("rating", 0.0),
            price = optString("price"),
            description = optString("description"),
            imageUrls = optJSONArray("imageUrls").toStringList()
        )
    }

    private fun JSONArray?.toStringList(): List<String> {
        if (this == null) return emptyList()

        return buildList {
            for (index in 0 until length()) {
                add(optString(index))
            }
        }
    }

    companion object {
        // link for the api you pulling frm
        private const val GAMES_URL = "https://xkj88o.mockapi.dog/"
    }
}
