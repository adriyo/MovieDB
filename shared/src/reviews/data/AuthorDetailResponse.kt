package reviews.data


import kotlinx.serialization.Serializable

@Serializable
data class AuthorDetailResponse(
    val name: String?,
    val username: String?,
    val avatarPath: String?,
    val rating: Float?
)