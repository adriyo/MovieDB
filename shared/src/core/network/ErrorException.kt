package core.network

import core.networkS.ErrorResponse
import kotlinx.serialization.json.Json

class ErrorException(statusCode: Int, message: String?) : Exception(message) {
    companion object {
        fun fromResponse(
            statusCode: Int,
            body: String,
            json: Json
        ): ErrorException {
            return try {
                val parsed = json.decodeFromString<ErrorResponse>(body)
                ErrorException(
                    parsed.statusCode,
                    parsed.statusMessage.ifBlank { body }
                )
            } catch (_: Exception) {
                ErrorException(statusCode, body)
            }
        }

        fun fromThrowable(
            message: String? = null,
            t: Throwable
        ): ErrorException = ErrorException(
            statusCode = 0,
            message = message ?: t.message,
        )
    }
}