package movies.domain


import kotlinx.serialization.Serializable

@Serializable
data class Movie(
    val id: Int = 0,
    val title: String = "",
    val overview: String = "",
    val adult: Boolean = false,
    val backdropPath: String = "",
    val genreIds: List<Int> = emptyList(),
    val originalLanguage: String = "",
    val originalTitle: String = "",
    val popularity: Double = 0.0,
    val posterPath: String = "",
    val releaseDate: String = "",
    val softcore: Boolean = false,
    val video: Boolean = false,
    val voteAverage: Double = 0.0,
    val voteCount: Int = 0
)