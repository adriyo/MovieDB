package genres.ui

import core.network.ErrorException
import genres.domain.Genre
import genres.domain.IMovieGenreRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class GenreViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `shoulld load genres on init successfully`() = runTest {
        val actualData = (1 until 20).map { i ->
            Genre(i, "Genre $i")
        }
        val fakeRepository = object : IMovieGenreRepository {
            override suspend fun getGenres(): List<Genre> = actualData
        }

        val viewModel = GenreViewModel(fakeRepository)
        assertTrue(viewModel.isLoading.value)
        dispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.isLoading.value)
        assertEquals(actualData.size, viewModel.genres.value.size)
        assertEquals(actualData[0].name, viewModel.genres.value[0].name)
    }

    @Test
    fun `should catch error when repository throw exceptino`() = runTest {
        val actualError = "Couldnt connect to server"
        val fakeRepository = object : IMovieGenreRepository {
            override suspend fun getGenres(): List<Genre> =
                throw ErrorException(statusCode = 101, message = actualError)
        }

        val viewModel = GenreViewModel(fakeRepository)
        dispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.isLoading.value)
        assertEquals(actualError, viewModel.error.value)
        assertTrue(viewModel.genres.value.isEmpty())
    }

    @Test
    fun `should show data when retry is triggered`() = runTest {
        val actualData = (1 until 20).map { i ->
            Genre(i, "Genre $i")
        }
        val actualError = "Couldnt connect to server"
        var apiCallCount = 0
        val fakeRepository = object : IMovieGenreRepository {
            override suspend fun getGenres(): List<Genre> {
                apiCallCount++
                if (apiCallCount == 1) {
                    throw ErrorException(statusCode = 0, message = actualError)
                }

                return actualData
            }
        }

        val viewModel = GenreViewModel(fakeRepository)
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals(actualError, viewModel.error.value)
        viewModel.retry()
        dispatcher.scheduler.advanceUntilIdle()
        assertFalse(viewModel.isLoading.value)
        assertEquals(actualData.size, viewModel.genres.value.size)
    }

}