package movies.data

import genres.domain.Genre
import movies.domain.IMoviesRepository
import movies.domain.Movie
import movies.domain.MovieDetail
import movies.domain.MoviesPage
import movies.domain.SpokenLanguage
import movies.domain.Video
import movies.domain.VideosPage
import reviews.data.AuthorDetailResponse
import reviews.data.ReviewResponse
import reviews.domain.AuthorDetail
import reviews.domain.Review
import reviews.domain.ReviewsPage

class MovieRepository(
    private val apiService: MovieApiService
) : IMoviesRepository {

    override suspend fun getMovies(genreId: Int, page: Int, sortBy: String): MoviesPage {
        val response = apiService.discoverMovies(genreId, page, sortBy)
        return MoviesPage(
            page = response.page,
            results = response.results?.map { it.toMovie() } ?: emptyList(),
            totalPages = response.totalPages,
            totalResults = response.totalResults
        )
    }

    override suspend fun getMovieDetail(movieId: Int): MovieDetail {
        val response = apiService.getMovieDetail(movieId)
        return response.toMovieDetail()
    }

    override suspend fun getMovieReviews(movieId: Int, page: Int): ReviewsPage {
        val response = apiService.getReviews(movieId, page)
        return ReviewsPage(
            page = response.page,
            results = response.results?.map { it.toReview() } ?: emptyList(),
            totalPages = response.totalPages,
            totalResults = response.totalResults
        )
    }

    override suspend fun getMovieVideos(movieId: Int): VideosPage {
        val response = apiService.getVideos(movieId)
        return VideosPage(
            id = response.id,
            results = response.results?.map { it.toDomainVideo() } ?: emptyList()
        )
    }

    private fun MovieResultResponse.toMovie(): Movie {
        return Movie(
            id = id,
            title = title,
            overview = overview ?: "",
            posterPath = posterPath ?: "",
            releaseDate = releaseDate ?: "",
            voteAverage = voteAverage ?: 0.0,
            genreIds = genreIds ?: emptyList(),
            adult = adult ?: false,
            video = video ?: false,
            softcore = softcore ?: false,
            voteCount = voteCount ?: 0,
            popularity = popularity ?: 0.0,
            backdropPath = backdropPath ?: "",
            originalTitle = originalTitle ?: "",
            originalLanguage = originalLanguage ?: "",
        )
    }

    private fun MovieDetailResultResponse.toMovieDetail(): MovieDetail {
        return MovieDetail(
            id = id,
            title = title ?: "",
            overview = overview ?: "",
            posterPath = posterPath ?: "",
            backdropPath = backdropPath ?: "",
            releaseDate = releaseDate ?: "",
            runtime = runtime ?: 0,
            voteAverage = voteAverage ?: 0.0,
            genres = genres?.map { Genre(it.id, it.name) } ?: emptyList(),
            spokenLanguages = spokenLanguages?.map {
                SpokenLanguage(
                    englishName = it.englishName ?: "",
                    iso6391 = it.iso6391 ?: "",
                    name = it.name ?: "",
                )
            } ?: emptyList(),
            homepage = homepage ?: "",
            tagline = tagline ?: "",
            budget = budget ?: 0L,
            revenue = revenue ?: 0L,
        )
    }

    private fun ReviewResponse.toReview(): Review {
        return Review(
            author = author ?: "",
            authorDetails = authorDetails?.toAuthorDetail() ?: AuthorDetail(),
            content = content ?: "",
            createdAt = createdAt ?: "",
        )
    }

    private fun VideoResultResponse.toDomainVideo(): Video {
        return Video(
            id = id,
            name = name ?: "",
            site = site ?: "",
            key = key ?: "",
            size = size ?: 0,
            type = type ?: "",
            official = official ?: false,
        )
    }

    private fun AuthorDetailResponse.toAuthorDetail(): AuthorDetail {
        return AuthorDetail(
            name = name ?: "",
            username = username ?: "",
            avatarPath = avatarPath ?: "",
            rating = rating ?: 0f
        )
    }
}