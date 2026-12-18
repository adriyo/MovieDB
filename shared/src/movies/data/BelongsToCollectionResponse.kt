package movies.data


import kotlinx.serialization.Serializable

@Serializable
data class BelongsToCollectionResponse(
    val id: Int,
    val name: String?,
    val posterPath: String?,
    val backdropPath: String?
)