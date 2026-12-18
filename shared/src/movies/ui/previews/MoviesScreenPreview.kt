package movies.ui.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import core.theme.AppTheme
import movies.domain.Movie
import movies.ui.MoviesContent
import kotlin.collections.emptyList

@Preview
@Composable
fun MoviesLoadingPreview() {
    AppTheme {
        MoviesContent(isLoading = true)
    }
}

@Preview
@Composable
fun MoviesErrorPreview() {
    AppTheme {
        MoviesContent(error = "Failed to load")
    }
}

@Preview
@Composable
fun MoviesEmptyPreview() {
    AppTheme {
        MoviesContent(movies = emptyList())
    }
}

@Preview
@Composable
fun MoviesSuccessPreview() {
    AppTheme {
        MoviesContent(
            movies = (1 until 20).map {
                Movie(
                    id = it,
                    title = "Movie $it",
                    overview = "",
                    adult = false,
                    backdropPath = "",
                    genreIds = emptyList(),
                    originalLanguage = "",
                    originalTitle = "",
                    popularity = 0.0,
                    posterPath = "",
                    releaseDate = "",
                    softcore = false,
                    video = false,
                    voteAverage = 0.0,
                    voteCount = 0
                )
            }
        )
    }
}
