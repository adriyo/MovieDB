package movies.ui.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import core.theme.AppTheme
import movies.domain.Movie
import movies.domain.Video
import movies.ui.VideosContent

@Preview
@Composable
fun VideosLoadingPreview() {
    AppTheme {
        VideosContent(isLoading = true, error = null)
    }
}

@Preview
@Composable
fun VideosErrorPreview() {
    AppTheme {
        VideosContent(
            isLoading = false,
            error = "Failed",
            onRetry = {}
        )
    }
}

@Preview
@Composable
fun VideosEmptyPreview() {
    AppTheme {
        VideosContent(
            isLoading = false,
            error = null,
            videos = emptyList(),
        )
    }
}

@Preview
@Composable
fun VideosSuccessPreview() {
    val videos = listOf(
        Video(
            id = "1",
            name = "Official Trailer",
            site = "YouTube",
            key = "qwerty",
            size = 1080,
            type = "Trailer",
            official = true
        ),
        Video(
            id = "2",
            name = "Teaser",
            site = "YouTube",
            key = "qwerty2",
            size = 720,
            type = "Truck",
            official = false
        )
    )

    AppTheme {
        VideosContent(
            isLoading = false,
            error = null,
            movie = Movie(
                title = "Hello Movie",

            ),
            selectedVideo = videos.first(),
            videos = videos
        )
    }
}
