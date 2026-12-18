package movies.data

import core.network.ApiClient
import reviews.data.GetReviewResponse

class MovieApiService(
    private val apiClient: ApiClient
) {

    suspend fun discoverMovies(genreId: Int, page: Int, sortBy: String): DiscoverMovieResponse {
        return apiClient.get(
            "/3/discover/movie",
            queryParams = listOf(
                "with_genres" to genreId.toString(),
                "page" to page.toString(),
                "sort_by" to sortBy
            )
        )
    }

    suspend fun getMovieDetail(movieId: Int): MovieDetailResultResponse {
        return apiClient.get("/3/movie/$movieId")
    }

    suspend fun getReviews(movieId: Int, page: Int): GetReviewResponse {
        return apiClient.get(
            "/3/movie/$movieId/reviews",
            queryParams = listOf("page" to page.toString())
        )
    }

    suspend fun getVideos(movieId: Int): GetVideoResponse {
        return apiClient.get("/3/movie/$movieId/videos")
    }

}