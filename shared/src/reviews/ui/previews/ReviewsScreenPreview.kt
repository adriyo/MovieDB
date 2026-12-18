package reviews.ui.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import core.theme.AppTheme
import reviews.domain.AuthorDetail
import reviews.domain.Review
import reviews.ui.ReviewsContent

@Preview
@Composable
fun ReviewsLoadingPreview() {
    AppTheme {
        ReviewsContent(isLoading = true)
    }
}

@Preview
@Composable
fun ReviewsErrorPreview() {
    AppTheme {
        ReviewsContent(error = "Failed to load")
    }
}

@Preview
@Composable
fun ReviewsEmptyPreview() {
    AppTheme {
        ReviewsContent(reviews = emptyList())
    }
}

@Preview
@Composable
fun ReviewsSuccessPreview() {
    AppTheme {
        ReviewsContent(
            reviews = (1 until 20).map {
                Review(
                    author = "John Doe",
                    content = "Great movie!",
                    createdAt = "2020-01-19T21:30:46Z",
                    authorDetails = AuthorDetail(
                        name = "Detail Name",
                        username = "username",
                        avatarPath = "",
                        rating = 8f
                    )
                )
            }
        )
    }
}
