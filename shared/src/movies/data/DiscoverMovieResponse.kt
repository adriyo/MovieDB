package movies.data


import kotlinx.serialization.Serializable

@Serializable
data class DiscoverMovieResponse(
    val page: Int,
    val results: List<MovieResultResponse>?,
    val totalPages: Int,
    val totalResults: Int
)