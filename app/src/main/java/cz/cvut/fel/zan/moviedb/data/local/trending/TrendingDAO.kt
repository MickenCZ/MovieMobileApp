package cz.cvut.fel.zan.moviedb.data.local.trending

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

/*
* The table should only have 20 trending movies at a time,
* making them fresh each day.
* */
@Dao
interface TrendingDAO {
    @Query("SELECT * FROM trending_movie")
    suspend fun getMovies(): List<TrendingMovieEntity>

    @Query("SELECT MAX(lastTrending) FROM trending_movie")
    suspend fun getLastUpdateTime(): Long?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovies(movies: List<TrendingMovieEntity>)

    @Query("DELETE FROM trending_movie")
    suspend fun clearMovies();
}