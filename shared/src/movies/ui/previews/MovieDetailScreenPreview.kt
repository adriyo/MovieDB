package movies.ui.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import core.theme.AppTheme
import genres.domain.Genre
import movies.domain.MovieDetail
import movies.ui.MovieDetailContent
import kotlin.collections.emptyList

@Preview
@Composable
fun MovieDetailsLoadingPreview() {
    AppTheme {
        MovieDetailContent(details = null, isLoading = true, error = null)
    }
}

@Preview
@Composable
fun MovieDetailsErrorPreview() {
    AppTheme {
        MovieDetailContent(details = null, isLoading = false, error = "Failed to load")
    }
}

@Preview
@Composable
fun MovieDetailsSuccessPreview() {
    AppTheme {
        MovieDetailContent(
            details = MovieDetail(
                id = 1,
                title = "Sample Movie",
                overview = "Cityscape Skeletons Taking shape and growing skin Layer and layer is peeled away Exhausted From the repetition of always needing to rebuild Worn down faces in colorful barren places City lights and skylines Guiding home our wandering minds Tucking us into tortoise shells Suppressing the outside sounds of relentless consciousness Where is contemplative terrain that sleeps with the setting sun? This nocturnal apathy Binging on shadow and smoke It's endlessly coming undone When the ground falls out who will take my hands? When things fall apart, who will take my hand?",
                releaseDate = "2024-01-01",
                runtime = 120,
                voteAverage = 8.5,
                genres = listOf(Genre(1, "Action")),
                spokenLanguages = emptyList(),
            ),
            isLoading = false,
            error = null
        )
    }
}
