package cz.cvut.fel.zan.moviedb.model

data class MovieDetail(
    val id: Long,
    val title: String,
    val backdropURL: String,
    val releaseDate: String,
    val voteAverage: Double,
    val voteCount: Int,
    val runtime: Int,
    val revenue: Int,
    val spokenLanguages: List<String>,
    val productionCountries: List<String>,
    val productionCompanies: List<String>
) {
    fun toMovie() = Movie(id, title, backdropURL, releaseDate, voteCount, voteAverage)
}
