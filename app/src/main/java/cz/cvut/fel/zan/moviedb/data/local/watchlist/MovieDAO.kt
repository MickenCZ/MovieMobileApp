package cz.cvut.fel.zan.moviedb.data.local.watchlist

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieDAO {
    @Query("SELECT * FROM movie")
    fun getWatchList(): Flow<List<MovieEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToWatchList(movies: MovieEntity)

    @Query("DELETE FROM movie WHERE id = :movieId")
    suspend fun removeFromWatchListById(movieId: Int)

    @Query("SELECT EXISTS(SELECT 1 FROM movie WHERE id = :movieId)")
    fun isInWatchList(movieId: Long): Flow<Boolean>
}