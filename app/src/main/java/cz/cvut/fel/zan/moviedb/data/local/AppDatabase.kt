package cz.cvut.fel.zan.moviedb.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import cz.cvut.fel.zan.moviedb.data.local.trending.TrendingDAO
import cz.cvut.fel.zan.moviedb.data.local.trending.TrendingMovieEntity
import cz.cvut.fel.zan.moviedb.data.local.watchlist.MovieDAO
import cz.cvut.fel.zan.moviedb.data.local.watchlist.MovieEntity

@Database(entities = [TrendingMovieEntity::class, MovieEntity::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun trendingDAO(): TrendingDAO
    abstract fun movieDAO(): MovieDAO
}
