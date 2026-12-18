package movies.data


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VideoResultResponse(
    @SerialName("iso_639_1")
    val iso6391: String?,
    @SerialName("iso_3166_1")
    val iso31661: String?,
    val name: String?,
    val key: String?,
    val site: String?,
    val size: Int?,
    val type: String?,
    val official: Boolean?,
    val publishedAt: String?,
    val id: String
)