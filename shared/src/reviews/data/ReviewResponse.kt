package reviews.data


import kotlinx.serialization.Serializable

@Serializable
data class ReviewResponse(
    val author: String?,
    val authorDetails: AuthorDetailResponse?,
    val content: String?,
    val createdAt: String?,
    val id: String,
    val updatedAt: String?,
    val url: String?
)