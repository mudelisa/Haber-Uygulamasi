package com.example.mynewsapp

import androidx.annotation.StringRes

enum class NewsCategory(val apiName: String, @StringRes val label: Int) {
    GENERAL("general", R.string.category_general),
    BUSINESS("business", R.string.category_business),
    ENTERTAINMENT("entertainment", R.string.category_entertainment),
    HEALTH("health", R.string.category_health),
    SCIENCE("science", R.string.category_science),
    SPORTS("sports", R.string.category_sports),
    TECHNOLOGY("technology", R.string.category_technology)
}
