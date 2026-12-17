# Android News App

An Android app that shows the latest news by category, with search and favorites. Built with Kotlin and Jetpack Compose.

I developed it on top of an existing tutorial project. The original project had the news list, categories, search and opening an article inside the app.

## Added features

- **Favorites:** Tap the heart to save an article. Saved articles stay on the phone after the app is closed.
- **Sharing:** Share an article through other apps on the phone.
- **Turkish interface:** Menus, categories and messages are in Turkish. The news itself is in English.
- **Status screens:** Loading, no results and connection error screens, with a retry button.
- **Private API key:** The key is not stored in the code. It is read from `local.properties`.

## Files

In `app/src/main/java/com/example/mynewsapp/`:

| File | Purpose |
|---|---|
| `MainActivity.kt`, `Route.kt` | Navigation between pages |
| `HomePage.kt` | News list, categories and search |
| `FavoritesPage.kt` | Saved articles |
| `NewsArticlePage.kt` | Article view |
| `NewsComponents.kt` | News card, favorite and share buttons |
| `NewsViewModel.kt` | Fetches the news and holds the screen state |
| `FavoritesStore.kt` | Stores favorites on the phone |

## Technologies

Kotlin, Jetpack Compose, Material 3, Navigation Compose, ViewModel, LiveData, Coil, kotlinx.serialization, [NewsAPI](https://newsapi.org)

## Running the app

1. Open the project in Android Studio.
2. Get a free API key from [newsapi.org](https://newsapi.org).
3. Add this line to the `local.properties` file in the project folder:

   ```
   NEWS_API_KEY=your_key
   ```

4. Run the app on a phone or emulator with Android 8.0 or later.
