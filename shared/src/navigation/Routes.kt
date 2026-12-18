package navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import movies.domain.Movie

@Serializable
sealed interface Route : NavKey

@Serializable
data object GenresRoute : Route

@Serializable
data class MoviesRoute(val genreId: Int, val genreName: String) : Route

@Serializable
data class MovieDetailRoute(val movie: Movie) : Route

@Serializable
data class ReviewsRoute(val movie: Movie) : Route

@Serializable
data class VideosRoute(val movie: Movie) : Route

