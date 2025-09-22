package cz.cvut.fel.zan.moviedb.data.remote

import cz.cvut.fel.zan.moviedb.BuildConfig
import cz.cvut.fel.zan.moviedb.data.remote.api.MovieDetailAPI
import cz.cvut.fel.zan.moviedb.data.remote.api.SearchMovieAPI
import cz.cvut.fel.zan.moviedb.data.remote.api.SimilarMovieAPI
import cz.cvut.fel.zan.moviedb.data.remote.api.TrendingMovieAPI
import cz.cvut.fel.zan.moviedb.data.remote.api.WatchListAPI
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private const val BASE_URL = "https://api.themoviedb.org/3/"

    @Provides
    @Singleton
    fun provideAuthInterceptor(): Interceptor {
        return Interceptor { chain ->
            val token = BuildConfig.TMDB_BEARER_TOKEN
            val request = chain.request().newBuilder()
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", "Bearer $token")
                .build()
            chain.proceed(request)
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(authInterceptor: Interceptor): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
    }

    @Provides
    @Singleton
    fun provideTrendingMovieAPI(retrofit: Retrofit): TrendingMovieAPI {
        return retrofit.create(TrendingMovieAPI::class.java)
    }

    @Provides
    @Singleton
    fun provideSearchMovieAPI(retrofit: Retrofit): SearchMovieAPI {
        return retrofit.create(SearchMovieAPI::class.java)
    }

    @Provides
    @Singleton
    fun provideMovieDetailAPI(retrofit: Retrofit): MovieDetailAPI {
        return retrofit.create(MovieDetailAPI::class.java)
    }

    @Provides
    @Singleton
    fun provideWatchListAPI(retrofit: Retrofit):WatchListAPI {
        return retrofit.create(WatchListAPI::class.java)
    }

    @Provides
    @Singleton
    fun provideSimilarMovieAPI(retrofit: Retrofit):SimilarMovieAPI {
        return retrofit.create(SimilarMovieAPI::class.java)
    }


}