package core.network

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonNamingStrategy

val AppJson = Json {
    ignoreUnknownKeys = true
    namingStrategy = JsonNamingStrategy.SnakeCase
}
