package core.networkS

import kotlinx.serialization.Serializable

@Serializable
data class ErrorResponse(
    val success: Boolean = false,
    val statusCode: Int = 0,
    val statusMessage: String = ""
)