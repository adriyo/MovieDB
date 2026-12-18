package movies.domain


data class Video(
    val iso6391: String = "",
    val iso31661: String = "",
    val name: String = "",
    val key: String = "",
    val site: String = "",
    val size: Int = 0,
    val type: String = "",
    val official: Boolean = false,
    val publishedAt: String = "",
    val id: String = ""
)