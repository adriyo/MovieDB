package core

import configuration.data.ConfigurationApiService
import configuration.data.DataStoreConfiguration
import configuration.data.ConfigurationRepository
import configuration.domain.IConfigurationRepository
import core.network.ApiClient
import genres.data.GenreApiService
import genres.data.MovieGenreRepository
import genres.domain.IMovieGenreRepository
import movies.data.MovieApiService
import movies.data.MovieRepository
import movies.data.MoviesPagingSource
import movies.domain.IMoviesRepository
import reviews.data.ReviewsPagingSource

class AppContainer(
    val apiClient: ApiClient,
    val dataStoreConfiguration: DataStoreConfiguration,
) {
    fun moviesPagingSource(genreId: Int): MoviesPagingSource {
        return MoviesPagingSource(
            repository = movieRepository,
            genreId = genreId,
        )
    }

    fun reviewsPagingSource(movieId: Int): ReviewsPagingSource {
        return ReviewsPagingSource(
            repository = movieRepository,
            movieId = movieId,
        )
    }

    val configurationRepository: IConfigurationRepository
        get() = ConfigurationRepository(
            apiService = ConfigurationApiService(apiClient = apiClient),
            dataStoreConfiguration = dataStoreConfiguration,
        )

    val movieGenreRepository: IMovieGenreRepository
        get() = MovieGenreRepository(apiService = GenreApiService(apiClient = apiClient))

    val movieRepository: IMoviesRepository
        get() = MovieRepository(MovieApiService(apiClient))
}