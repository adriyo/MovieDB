package movies.data


import kotlinx.serialization.Serializable

@Serializable
data class GetVideoResponse(
    val id: Int,
    val results: List<VideoResultResponse>?
)