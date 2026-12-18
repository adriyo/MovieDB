package genres.ui.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import core.theme.AppTheme
import genres.domain.Genre
import genres.ui.GenreContent

@Preview
@Composable
fun GenreScreenLoadingPreview() {
    AppTheme {
        GenreContent(genres = emptyList(), isLoading = true, error = null)
    }
}

@Preview
@Composable
fun GenreScreenErrorPreview() {
    AppTheme {
        GenreContent(genres = emptyList(), isLoading = false, error = "Network error")
    }
}

@Preview
@Composable
fun GenreScreenEmptyPreview() {
    AppTheme {
        GenreContent(genres = emptyList(), isLoading = false, error = null)
    }
}

@Preview
@Composable
fun GenreScreenSuccessPreview() {
    AppTheme {
        GenreContent(
            genres =
                (1 until 20).map { i ->
                    Genre(i, "Genre $i")
                },
            isLoading = false,
            error = null
        )
    }
}