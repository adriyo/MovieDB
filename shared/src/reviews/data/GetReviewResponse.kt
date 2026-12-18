package reviews.data


import kotlinx.serialization.Serializable

@Serializable
data class GetReviewResponse(
    val id: Int,
    val page: Int,
    val results: List<ReviewResponse>?,
    val totalPages: Int,
    val totalResults: Int
)