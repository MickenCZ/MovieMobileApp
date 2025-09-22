package cz.cvut.fel.zan.moviedb.data.local

import android.content.Context
import androidx.room.Room
import cz.cvut.fel.zan.moviedb.data.local.trending.TrendingDAO
import cz.cvut.fel.zan.moviedb.data.local.watchlist.MovieDAO
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideContext(@ApplicationContext application: Context): Context {
        return application.applicationContext
    }

    @Provides
    @Singleton
    fun provideAppDatabase(context: Context): AppDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "movie_database"
        )
            //.fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideTrendingDAO(appDatabase: AppDatabase): TrendingDAO {
        return appDatabase.trendingDAO()
    }

    @Provides
    @Singleton
    fun provideMovieDAO(appDatabase: AppDatabase): MovieDAO {
        return appDatabase.movieDAO()
    }
}