package cz.cvut.fel.zan.moviedb.data.remote.movieDetails

import com.google.gson.annotations.SerializedName
import cz.cvut.fel.zan.moviedb.model.MovieDetail

data class MovieDetailDTO(
    @SerializedName("id") val id: Long,
    @SerializedName("title") val title: String,
    @SerializedName("backdrop_path") val backdropPath: String,
    @SerializedName("release_date") val releaseDate: String,
    @SerializedName("vote_average") val voteAverage: Double,
    @SerializedName("vote_count") val voteCount: Int,
    @SerializedName("runtime") val runtime: Int,
    @SerializedName("revenue") val revenue: Int,
    @SerializedName("spoken_languages") val spokenLanguages: List<LanguageDTO>,
    @SerializedName("production_countries") val productionCountries: List<ProductionCountryDTO>,
    @SerializedName("production_companies") val productionCompanies: List<ProductionCompanyDTO>
) {
    fun toMovieDetail() = MovieDetail(
        id,
        title,
        "https://image.tmdb.org/t/p/w300${backdropPath}",
        releaseDate,
        voteAverage,
        voteCount,
        runtime,
        revenue,
        spokenLanguages.map { it.toLanguageString() },
        productionCountries.map { it.toCountryString() },
        productionCompanies.map { it.toCompanyString() }
    )
}