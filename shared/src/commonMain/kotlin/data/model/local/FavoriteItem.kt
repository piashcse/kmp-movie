package data.model.local

import kotlinx.serialization.Serializable
import utils.getCurrentTimestamp

@Serializable
data class FavoriteItem(
    val id: Int,
    val mediaType: MediaType,
    val title: String,
    val posterPath: String?,
    val releaseDate: String?,
    val addedAt: Long,
) {
    constructor(
        id: Int,
        mediaType: MediaType,
        title: String,
        posterPath: String?,
        releaseDate: String?,
    ) : this(id, mediaType, title, posterPath, releaseDate, getCurrentTimestamp())
}

enum class MediaType {
    MOVIE, TV, PERSON
}
