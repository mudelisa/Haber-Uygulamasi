package com.example.mynewsapp

import kotlinx.serialization.Serializable

@Serializable
object HomePageScreen

@Serializable
object FavoritesScreen

@Serializable
data class NewsArticleScreen(
    val url: String
)
