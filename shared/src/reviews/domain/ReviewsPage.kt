package reviews.domain

data class ReviewsPage(
    val page: Int,
    val results: List<Review>,
    val totalPages: Int,
    val totalResults: Int,
)