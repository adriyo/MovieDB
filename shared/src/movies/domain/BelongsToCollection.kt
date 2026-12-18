package movies.domain

import kotlinx.serialization.Serializable


@Serializable
data class BelongsToCollection(
    val id: Int = 0,
    val name: String = "",
    val posterPath: String = "",
    val backdropPath: String = ""
)