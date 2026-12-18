package movies.ui

import configuration.domain.IConfigurationRepository
import core.network.ErrorException
import genres.domain.Genre
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import movies.domain.IMoviesRepository
import movies.domain.Movie
import movies.domain.MovieDetail
import movies.domain.MoviesPage
import movies.domain.VideosPage
import reviews.domain.ReviewsPage
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

@OptIn(ExperimentalCoroutinesApi::class)
class MovieDetailViewModelTest {

    private val dispatcher = StandardTestDispatcher()
    private val actualMovies = listOf(
        Movie(
            id = 1,
            title = "Movie"
        )
    )
    private val actualMovieDetail = MovieDetail(
        id = actualMovies.first().id,
        title = actualMovies.first().title,
        genres = listOf(
            Genre(
                id = 1,
                name = "Genre 1"
            )
        )
    )

    private val actualError = ErrorException(1, "Error network")

    @BeforeTest
    fun setup() = Dispatchers.setMain(dispatcher)

    @AfterTest
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `should load movie detail successfully`() = runTest {
        val fakeRepository = FakeRepository(movieDetail = actualMovieDetail)
        val fakeConfigurationRepository = FakeConfigurationRepository()
        val viewModel =
            MovieDetailViewModel(fakeRepository, fakeConfigurationRepository, actualMovieDetail)
        dispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.isLoading.value)
        assertEquals(actualMovieDetail.title, viewModel.detail.value?.title)
        assertEquals(actualMovieDetail.genres.size, viewModel.detail.value?.genres!!.size)
        assertEquals(null, viewModel.error.value)
    }

    @Test
    fun `should catch error when repository throw exception`() = runTest {
        val fakeRepository = FakeRepository(error = actualError)
        val fakeConfigurationRepository = FakeConfigurationRepository()
        val viewModel =
            MovieDetailViewModel(fakeRepository, fakeConfigurationRepository, actualMovieDetail)
        dispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.isLoading.value)
        assertEquals(actualError.message, viewModel.error.value)
    }

    @Test
    fun `should retry loading movie details`() = runTest {
        val fakeRepository = FakeRepository(error = actualError)
        val fakeConfigurationRepository = FakeConfigurationRepository()
        val viewModel =
            MovieDetailViewModel(fakeRepository, fakeConfigurationRepository, actualMovieDetail)
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals(actualError.message, viewModel.error.value)
        fakeRepository.error = null
        fakeRepository.movieDetail = actualMovieDetail
        viewModel.retry()
        dispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.isLoading.value)
        assertEquals(actualMovieDetail.title, viewModel.detail.value?.title)
        assertEquals(null, viewModel.error.value)
    }

    class FakeConfigurationRepository : IConfigurationRepository {
        override val secureBaseUrl: Flow<String>
            get() = flow {
                emit("secureBaseUrl")
            }

        override suspend fun getConfiguration() {
            TODO("Not yet implemented")
        }

    }

    class FakeRepository(
        var error: Throwable? = null,
        var movieDetail: MovieDetail? = null,
    ) : IMoviesRepository {
        override suspend fun getMovies(
            genreId: Int,
            page: Int,
            sortBy: String
        ): MoviesPage {
            TODO("Not yet implemented")
        }

        override suspend fun getMovieDetail(movieId: Int): MovieDetail {
            if (error != null) {
                throw error!!
            }
            return movieDetail!!
        }

        override suspend fun getMovieReviews(
            movieId: Int,
            page: Int
        ): ReviewsPage {
            TODO("Not yet implemented")
        }

        override suspend fun getMovieVideos(movieId: Int): VideosPage {
            TODO("Not yet implemented")
        }

    }
}
