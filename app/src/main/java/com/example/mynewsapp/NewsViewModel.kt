package com.example.mynewsapp

import android.app.Application
import android.util.Log
import androidx.annotation.StringRes
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.kwabenaberko.newsapilib.NewsApiClient
import com.kwabenaberko.newsapilib.models.request.EverythingRequest
import com.kwabenaberko.newsapilib.models.request.TopHeadlinesRequest
import com.kwabenaberko.newsapilib.models.response.ArticleResponse

data class NewsUiState(
    val items: List<NewsItem> = emptyList(),
    val isLoading: Boolean = false,
    @StringRes val error: Int? = null,
    val category: NewsCategory? = NewsCategory.GENERAL // arama yapılınca null olur
)

class NewsViewModel(application: Application) : AndroidViewModel(application) {

    private val favoritesStore = FavoritesStore(application)
    private val newsApiClient = NewsApiClient(BuildConfig.NEWS_API_KEY)

    private val _uiState = MutableLiveData(NewsUiState())
    val uiState: LiveData<NewsUiState> = _uiState

    private val _favorites = MutableLiveData(favoritesStore.load())
    val favorites: LiveData<List<NewsItem>> = _favorites

    // Geç gelen eski cevapların yeni listeyi ezmemesi için her isteğe numara verilir
    private var lastRequestId = 0
    private var lastQuery = ""

    init {
        fetchCategory(NewsCategory.GENERAL)
    }

    fun fetchCategory(category: NewsCategory) {
        val requestId = startLoading(category) ?: return
        val request = TopHeadlinesRequest.Builder()
            .language(NEWS_LANGUAGE)
            .category(category.apiName)
            .build()
        newsApiClient.getTopHeadlines(request, callback(requestId, category))
    }

    fun search(query: String) {
        lastQuery = query
        val requestId = startLoading(null) ?: return
        val request = EverythingRequest.Builder()
            .language(NEWS_LANGUAGE)
            .q(query)
            .build()
        newsApiClient.getEverything(request, callback(requestId, null))
    }

    fun retry() {
        val category = _uiState.value?.category
        if (category != null) fetchCategory(category) else search(lastQuery)
    }

    fun toggleFavorite(item: NewsItem) {
        val current = _favorites.value.orEmpty()
        val updated = if (current.any { it.url == item.url }) {
            current.filterNot { it.url == item.url }
        } else {
            listOf(item) + current // son eklenen en üstte
        }
        _favorites.value = updated
        favoritesStore.save(updated)
    }

    fun findItem(url: String): NewsItem? =
        _uiState.value?.items?.find { it.url == url }
            ?: _favorites.value?.find { it.url == url }

    // Yükleme durumuna geçer. API anahtarı yoksa hata gösterir ve null döner.
    private fun startLoading(category: NewsCategory?): Int? {
        lastRequestId++
        if (BuildConfig.NEWS_API_KEY.isEmpty()) {
            _uiState.value = NewsUiState(error = R.string.error_api_key, category = category)
            return null
        }
        _uiState.value = NewsUiState(isLoading = true, category = category)
        return lastRequestId
    }

    private fun callback(requestId: Int, category: NewsCategory?) =
        object : NewsApiClient.ArticlesResponseCallback {
            override fun onSuccess(response: ArticleResponse?) {
                if (requestId != lastRequestId) return
                val items = response?.articles.orEmpty()
                    .mapNotNull { it.toNewsItem() }
                    .distinctBy { it.url }
                _uiState.postValue(NewsUiState(items = items, category = category))
            }

            override fun onFailure(throwable: Throwable?) {
                if (requestId != lastRequestId) return
                Log.w("NewsViewModel", "Haberler alınamadı", throwable)
                _uiState.postValue(
                    NewsUiState(error = R.string.error_load, category = category)
                )
            }
        }

    private companion object {
        const val NEWS_LANGUAGE = "en"
    }
}
