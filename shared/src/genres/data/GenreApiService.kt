package genres.data

import core.network.ApiClient

class GenreApiService(
    private val apiClient: ApiClient
) {
    suspend fun getGenres(): MovieGenreResponse {
        return apiClient.get("/3/genre/movie/list")
    }
}