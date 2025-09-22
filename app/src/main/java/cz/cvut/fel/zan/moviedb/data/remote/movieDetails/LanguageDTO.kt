package cz.cvut.fel.zan.moviedb.data.remote.movieDetails

import com.google.gson.annotations.SerializedName

data class LanguageDTO(
    @SerializedName("english_name") val name: String
) {
    fun toLanguageString() = name
}