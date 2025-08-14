package com.anik.newsapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.anik.newsapp.presentation.bookmark.BookmarkScreen
import com.anik.newsapp.presentation.news.NewsListScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController, startDestination = BottomNavItem.Home.route) {
        composable(route = BottomNavItem.Home.route) {
            NewsListScreen()
        }
        composable(route = BottomNavItem.Bookmark.route) {
            BookmarkScreen()
        }
    }
}