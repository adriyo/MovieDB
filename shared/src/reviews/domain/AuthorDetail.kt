package reviews.domain


data class AuthorDetail(
    val name: String = "",
    val username: String = "",
    val avatarPath: String = "",
    val rating: Float = 0f,
)