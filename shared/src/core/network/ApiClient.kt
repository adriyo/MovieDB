package core.network

import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.cache.HttpCache
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

class ApiClient(
    val appEnvironment: AppEnvironment,
    val json: Json
) {

    val client = HttpClient {
        install(HttpCache)
        install(HttpTimeout) {
            requestTimeoutMillis = 15_000
            connectTimeoutMillis = 10_000
            socketTimeoutMillis = 15_000
        }
        install(Logging) {
            level = LogLevel.ALL
            logger = object : Logger {
                override fun log(message: String) {
                    println(message)
                }
            }
        }
    }


    suspend inline fun <reified T> get(
        path: String,
        queryParams: List<Pair<String, String>> = emptyList()
    ): T {
        try {
            val url = buildUrl(path, queryParams)
            val response = client.get(url) {
                header("Authorization", "Bearer ${appEnvironment.bearerToken}")
                header("Accept", "application/json")
            }
            if (!response.status.isSuccess()) {
                throw ErrorException.fromResponse(
                    statusCode = response.status.value,
                    body = response.bodyAsText(),
                    json = json,
                )
            }
            return json.decodeFromString<T>(response.bodyAsText())
        } catch (e: HttpRequestTimeoutException) {
            throw ErrorException.fromThrowable(
                message = "Took too long to connect to the server",
                t = e
            )
        } catch (e: SerializationException) {
            throw ErrorException.fromThrowable(
                message = "Couldn't retrieve data from the server",
                t = e,
            )
        } catch (e: IllegalArgumentException) {
            throw ErrorException.fromThrowable(
                message = "Failed to show the data from the server",
                t = e,
            )
        } catch (e: Exception) {
            throw ErrorException.fromThrowable(
                message = "Couldn't connect to the server",
                t = e,
            )
        }
    }

    fun buildUrl(path: String, queryParams: List<Pair<String, String>>): String {
        val sb = StringBuilder()
        sb.append(appEnvironment.apiBaseUrl).append(path)
        if (queryParams.isNotEmpty()) {
            sb.append("?")
            queryParams.forEachIndexed { index, [key, value] ->
                sb.append("$key=$value")
                if (index < queryParams.size - 1) {
                    sb.append("&")
                }
            }
        }
        return sb.toString()
    }
}