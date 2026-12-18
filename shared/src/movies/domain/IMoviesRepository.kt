package movies.domain

import reviews.domain.ReviewsPage

interface IMoviesRepository {

    suspend fun getMovies(
        genreId: Int,
        page: Int = 1,
        sortBy: String = "popularity.desc"
    ): MoviesPage

    suspend fun getMovieDetail(movieId: Int): MovieDetail
    suspend fun getMovieReviews(movieId: Int, page: Int = 1): ReviewsPage
    suspend fun getMovieVideos(movieId: Int): VideosPage

}