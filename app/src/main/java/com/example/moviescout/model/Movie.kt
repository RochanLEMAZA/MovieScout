package com.example.moviescout.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class Movie(
    val rank: Int,
    val title: String,
    val description: String,
    val image: String,
    val genre: List<String>,
    val rating: String,
    val year: Int,
    @SerialName("imdb_link") val imdbLink: String
)
