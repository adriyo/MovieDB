package navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import core.AppContainer
import genres.ui.GenreScreen
import genres.ui.GenreViewModel
import kotlinx.serialization.serializer
import movies.domain.MovieDetail
import movies.ui.MovieDetailScreen
import movies.ui.MovieDetailViewModel
import movies.ui.MoviesScreen
import movies.ui.MoviesViewModel
import movies.ui.VideosScreen
import movies.ui.VideosViewModel
import reviews.ui.ReviewsScreen
import reviews.ui.ReviewsViewModel


@Composable
fun rememberMovieNavBackStack(vararg elements: Route): NavBackStack<Route> {
    return rememberSerializable(serializer = serializer()) {
        NavBackStack(*elements)
    }
}


@Composable
fun AppNavigation(appContainer: AppContainer) {
    val backstack = rememberMovieNavBackStack(GenresRoute)
    NavDisplay(
        backStack = backstack,
        onBack = { backstack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<GenresRoute> {
                GenreScreen(
                    viewModel = viewModel { GenreViewModel(appContainer.movieGenreRepository) },
                    onGenreClick = { genre ->
                        backstack.add(MoviesRoute(genre.id, genre.name))
                    }
                )
            }
            entry<MoviesRoute> { route ->
                MoviesScreen(
                    viewModel = viewModel {
                        MoviesViewModel(
                            configurationRepository = appContainer.configurationRepository,
                            repository = appContainer.movieRepository,
                            genreName = route.genreName,
                            genreId = route.genreId,
                        )
                    },
                    onBackClick = {
                        backstack.removeLastOrNull()
                    },
                    onMovieClick = { movie ->
                        backstack.add(MovieDetailRoute(movie))
                    }
                )
            }
            entry<MovieDetailRoute> { route ->
                MovieDetailScreen(
                    viewModel = viewModel {
                        MovieDetailViewModel(
                            repository = appContainer.movieRepository,
                            configurationRepository = appContainer.configurationRepository,
                            movieDetail = MovieDetail(
                                id = route.movie.id,
                                title = route.movie.title,
                                overview = route.movie.overview,
                                backdropPath = route.movie.backdropPath,
                                originalLanguage = route.movie.originalLanguage,
                                originalTitle = route.movie.originalTitle,
                                popularity = route.movie.popularity,
                                releaseDate = route.movie.releaseDate,
                                video = route.movie.video,
                                voteAverage = route.movie.voteAverage,
                                voteCount = route.movie.voteCount,
                            )
                        )
                    },
                    onBackClick = {
                        backstack.removeLastOrNull()
                    },
                    onReviewsClick = {
                        backstack.add(ReviewsRoute(route.movie))
                    },
                    onVideoClick = {
                        backstack.add(VideosRoute(route.movie))
                    }
                )
            }
            entry<VideosRoute> { route ->
                VideosScreen(
                    viewModel = viewModel {
                        VideosViewModel(
                            repository = appContainer.movieRepository,
                            initialMovie = route.movie,
                        )
                    },
                    onBackClick = { backstack.removeLastOrNull() }
                )
            }
            entry<ReviewsRoute> { route ->
                ReviewsScreen(
                    viewModel = viewModel {
                        ReviewsViewModel(
                            repository = appContainer.movieRepository,
                            initialMovie = route.movie,
                        )
                    },
                    onBackClick = { backstack.removeLastOrNull() }
                )
            }
        }
    )
}