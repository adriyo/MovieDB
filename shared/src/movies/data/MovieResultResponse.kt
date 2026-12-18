package movies.data


import kotlinx.serialization.Serializable

@Serializable
data class MovieResultResponse(
    val id: Int,
    val title: String,
    val overview: String?,
    val adult: Boolean?,
    val backdropPath: String?,
    val genreIds: List<Int>?,
    val originalLanguage: String?,
    val originalTitle: String?,
    val popularity: Double?,
    val posterPath: String?,
    val releaseDate: String?,
    val softcore: Boolean?,
    val video: Boolean?,
    val voteAverage: Double?,
    val voteCount: Int?
)