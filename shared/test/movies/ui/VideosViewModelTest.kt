package movies.ui

import core.network.ErrorException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import movies.domain.IMoviesRepository
import movies.domain.Movie
import movies.domain.MovieDetail
import movies.domain.MoviesPage
import movies.domain.Video
import movies.domain.VideosPage
import reviews.domain.ReviewsPage
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class VideosViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setup() = Dispatchers.setMain(dispatcher)

    @AfterTest
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `should load videos successfully`() = runTest {
        val actualData = listOf(
            Video(
                id = "1",
                name = "Official Trailer",
                site = "YouTube",
                key = "abc",
                size = 1080,
                type = "Trailer",
                official = true
            )
        )
        val actualMovie = Movie(title = "Movie 1")
        val fakeRepository = FakeRepository(videos = actualData)
        val viewModel = VideosViewModel(fakeRepository, initialMovie = actualMovie)
        dispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.isLoading.value)
        assertEquals(actualData.size, viewModel.videos.value.size)
        assertEquals(actualData.first().name, viewModel.videos.value.first().name)
        assertEquals(actualMovie.title, viewModel.movie.value!!.title)
    }

    @Test
    fun `should catch error when repository throw exception`() = runTest {
        val actualError = ErrorException(1, "Error network")
        val fakeRepository = FakeRepository(error = actualError)
        val actualMovie = Movie(title = "Movie 1")
        val viewModel = VideosViewModel(fakeRepository, initialMovie = actualMovie)
        dispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.isLoading.value)
        assertEquals(actualError.message, viewModel.error.value)
        assertTrue(viewModel.videos.value.isEmpty())
    }

    @Test
    fun `should retry loading videos`() = runTest {
        val actualData = listOf(
            Video(
                id = "1",
                name = "Official Trailer",
                site = "YouTube",
                key = "abc",
                size = 1080,
                type = "Trailer",
                official = true
            )
        )
        val actualError = ErrorException(1, "Error network")
        val fakeRepository = FakeRepository(error = actualError, videos = actualData)
        val actualMovie = Movie(title = "Movie 1")
        val viewModel = VideosViewModel(fakeRepository, initialMovie = actualMovie)
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals(actualError.message, viewModel.error.value)
        fakeRepository.error = null
        viewModel.retry()
        dispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.isLoading.value)
        assertEquals(actualData.size, viewModel.videos.value.size)
        assertEquals(null, viewModel.error.value)
    }

    class FakeRepository(
        var error: Throwable? = null,
        val videos: List<Video> = emptyList(),
    ) : IMoviesRepository {
        override suspend fun getMovies(
            genreId: Int,
            page: Int,
            sortBy: String
        ): MoviesPage {
            TODO("Not yet implemented")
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
            if (error != null) {
                throw error!!
            }

            return VideosPage(
                id = 1,
                results = videos,
            )
        }

    }

}
