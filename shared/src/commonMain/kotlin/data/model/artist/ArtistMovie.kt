package data.model.artist

import kotlinx.serialization.Serializable

@Serializable
data class ArtistMovie(
    val adult: Boolean,
    val backdropPath: String?,
    val character: String?,
    val creditId: String?,
    val genreIds: List<Int>?,
    val id: Int,
    val mediaType: String?,
    val order: Int?,
    val originalLanguage: String?,
    val originalTitle: String?,
    val overview: String?,
    val popularity: Double?,
    val posterPath: String?,
    val releaseDate: String?,
    val title: String?,
    val video: Boolean?,
    val voteAverage: Double?,
    val voteCount: Int?,
)
