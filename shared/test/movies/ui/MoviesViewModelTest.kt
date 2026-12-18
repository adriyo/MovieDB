package movies.ui

import androidx.paging.testing.asSnapshot
import configuration.domain.IConfigurationRepository
import core.network.ErrorException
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
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class MoviesViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @BeforeTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `should load movie by genre`() = runTest {
        val actualMovies = listOf(
            Movie(
                id = 1,
                title = "Movie",
            )
        )
        val fakeMovieRepository = FakeRepository(movies = actualMovies)
        val viewModel =
            MoviesViewModel(
                genreName = "Horror",
                genreId = 1,
                repository = fakeMovieRepository,
                configurationRepository = FakeConfigurationRepository()
            )

        val items = viewModel.movies.asSnapshot()
        assertEquals(actualMovies.size, items.size)
        assertEquals(actualMovies.first().title, items.first().title)
    }

    @Test
    fun `should catch error when repository throw exception`() = runTest {
        val actualError = ErrorException(1, "Error network")
        val fakeMovieRepository = FakeRepository(error = actualError)
        val viewModel =
            MoviesViewModel(
                genreName = "Horror",
                genreId = 1,
                repository = fakeMovieRepository,
                configurationRepository = FakeConfigurationRepository()
            )
        var expectedError: Throwable? = null
        try {
            viewModel.movies.asSnapshot()
        } catch (e: Exception) {
            expectedError = e
        }
        assertTrue(expectedError != null)
        assertTrue(expectedError.message!!.contains(actualError.message!!, ignoreCase = true))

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
        val error: Throwable? = null,
        val movies: List<Movie> = emptyList(),
    ) : IMoviesRepository {
        override suspend fun getMovies(
            genreId: Int,
            page: Int,
            sortBy: String
        ): MoviesPage {
            if (error != null) {
                throw error
            }

            return MoviesPage(
                page = 1,
                results = movies,
                totalPages = 1,
                totalResults = movies.size
            )
        }

        override suspend fun getMovieDetail(movieId: Int): MovieDetail {
            TODO("Not yet implemented")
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
