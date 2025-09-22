package cz.cvut.fel.zan.moviedb.data.remote.movieDetails

import com.google.gson.annotations.SerializedName

data class ProductionCountryDTO(
    @SerializedName("name") val name: String
) {
    fun toCountryString() = name
}
