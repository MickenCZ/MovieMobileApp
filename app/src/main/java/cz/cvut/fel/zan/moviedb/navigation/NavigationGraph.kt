package cz.cvut.fel.zan.moviedb.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import cz.cvut.fel.zan.moviedb.screens.MovieDetailScreen
import cz.cvut.fel.zan.moviedb.screens.SearchScreen
import cz.cvut.fel.zan.moviedb.screens.SimilarMoviesScreen
import cz.cvut.fel.zan.moviedb.screens.TrendingScreen
import cz.cvut.fel.zan.moviedb.screens.WatchListScreen
import cz.cvut.fel.zan.moviedb.viewmodel.MovieDetailViewModel
import cz.cvut.fel.zan.moviedb.viewmodel.SearchViewModel
import cz.cvut.fel.zan.moviedb.viewmodel.SimilarMoviesViewModel
import cz.cvut.fel.zan.moviedb.viewmodel.TrendingViewModel
import cz.cvut.fel.zan.moviedb.viewmodel.WatchListViewModel

@Composable
fun NavigationGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    val trendingViewModel: TrendingViewModel = viewModel()
    val searchViewModel: SearchViewModel = viewModel()
    val watchListViewModel: WatchListViewModel = viewModel()
    val movieDetailViewModel: MovieDetailViewModel = viewModel()
    val similarMoviesViewModel: SimilarMoviesViewModel = viewModel()

    NavHost(navController, startDestination = Screen.Trending.route, modifier = Modifier) {
        composable(Screen.Trending.route) { TrendingScreen(trendingViewModel, onNavigateToDetail = { movieId ->
            navController.navigate("movie_detail/$movieId")
        }) }

        composable(Screen.Search.route) { SearchScreen(searchViewModel, onNavigateToDetail = { movieId ->
            navController.navigate("movie_detail/$movieId")
        }) }

        composable(Screen.Watchlist.route) { WatchListScreen(watchListViewModel, onNavigateToDetail = { movieId ->
            navController.navigate("movie_detail/$movieId")
        }) }

        //already has conditional rendering
        composable(
            route = "movie_detail/{movieId}",
            arguments = listOf(navArgument("movieId") { type = NavType.IntType })
        ) { backStackEntry ->
            // stackoverflow magic to get id from path
            val movieId = backStackEntry.arguments?.getInt("movieId") ?: return@composable
            MovieDetailScreen(
                movieId = movieId.toLong(),
                onBackClick = { navController.popBackStack() },
                viewModel = movieDetailViewModel,
                onNavigateToSimilarMovies = {
                    navController.navigate("similar_movies/$movieId")
                }
            )
        }

        composable(
            route = "similar_movies/{movieId}",
            arguments = listOf(navArgument("movieId") {type = NavType.IntType})
        ) {backStackEntry ->
            val movieId = backStackEntry.arguments?.getInt("movieId") ?: return@composable
            SimilarMoviesScreen(
                movieId = movieId.toLong(),
                onBackClick = { navController.popBackStack() },
                viewModel = similarMoviesViewModel
            )
        }
    }
}