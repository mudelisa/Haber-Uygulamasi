package com.example.mynewsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.mynewsapp.ui.theme.MyNewsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val newsViewModel = ViewModelProvider(this)[NewsViewModel::class.java]

        setContent {
            MyNewsAppTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = HomePageScreen) {
                    composable<HomePageScreen> {
                        HomePage(
                            newsViewModel = newsViewModel,
                            onOpen = { navController.navigate(NewsArticleScreen(it.url)) },
                            onFavorites = {
                                navController.navigate(FavoritesScreen) { launchSingleTop = true }
                            }
                        )
                    }
                    composable<FavoritesScreen> {
                        FavoritesPage(
                            newsViewModel = newsViewModel,
                            onOpen = { navController.navigate(NewsArticleScreen(it.url)) },
                            onHome = { navController.popBackStack() }
                        )
                    }
                    composable<NewsArticleScreen> { entry ->
                        val route = entry.toRoute<NewsArticleScreen>()
                        NewsArticlePage(
                            url = route.url,
                            newsViewModel = newsViewModel,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
