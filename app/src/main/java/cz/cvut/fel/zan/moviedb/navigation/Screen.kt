package cz.cvut.fel.zan.moviedb.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val icon: ImageVector) {
    data object Trending : Screen("Trending", Icons.Default.Home)
    data object Search : Screen("Search", Icons.Default.Search)
    data object Watchlist : Screen("Watchlist", Icons.AutoMirrored.Filled.List)
}