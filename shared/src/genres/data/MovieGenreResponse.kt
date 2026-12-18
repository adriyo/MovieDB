package genres.data


import kotlinx.serialization.Serializable

@Serializable
data class MovieGenreResponse(
    val genres: List<GenreResponse>
)