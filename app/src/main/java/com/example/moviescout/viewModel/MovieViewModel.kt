package com.example.moviescout.viewModel

import android.content.Context
import com.example.moviescout.R
import com.example.moviescout.model.Movie
import kotlinx.serialization.json.Json
class MovieViewModel {

    private val jsonConfig = Json { ignoreUnknownKeys = true }


    fun getMovies(context: Context): List<Movie> {
        return try {
            val jsonString = context.resources.openRawResource(R.raw.movies)
                .bufferedReader()
                .use { it.readText() }

            jsonConfig.decodeFromString<List<Movie>>(jsonString)
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}