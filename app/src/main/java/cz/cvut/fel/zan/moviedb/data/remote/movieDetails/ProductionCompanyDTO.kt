package cz.cvut.fel.zan.moviedb.data.remote.movieDetails

import com.google.gson.annotations.SerializedName

data class ProductionCompanyDTO(
    @SerializedName("name") val name: String
) {
    fun toCompanyString() = name
}
