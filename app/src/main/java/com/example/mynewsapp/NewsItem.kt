package com.example.mynewsapp

import com.kwabenaberko.newsapilib.models.Article
import kotlinx.serialization.Serializable

// Ekranda gösterilen ve favorilere kaydedilen haber
@Serializable
data class NewsItem(
    val url: String,
    val title: String,
    val source: String,
    val imageUrl: String? = null
)

// Adresi veya başlığı olmayan haberler listeye alınmaz
fun Article.toNewsItem(): NewsItem? {
    val articleUrl: String = url ?: return null
    val articleTitle: String = title ?: return null
    if (articleTitle == "[Removed]") return null
    return NewsItem(
        url = articleUrl,
        title = articleTitle,
        source = source?.name.orEmpty(),
        imageUrl = urlToImage
    )
}
