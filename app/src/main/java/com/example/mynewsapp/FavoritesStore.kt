package com.example.mynewsapp

import android.content.Context
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

// Favorileri telefonda saklar, uygulama kapanınca silinmez
class FavoritesStore(context: Context) {

    private val preferences = context.getSharedPreferences("favorites", Context.MODE_PRIVATE)

    fun load(): List<NewsItem> {
        val saved = preferences.getString(KEY, null) ?: return emptyList()
        return try {
            Json.decodeFromString<List<NewsItem>>(saved)
        } catch (e: IllegalArgumentException) {
            emptyList()
        }
    }

    fun save(items: List<NewsItem>) {
        preferences.edit().putString(KEY, Json.encodeToString(items)).apply()
    }

    private companion object {
        const val KEY = "items"
    }
}
