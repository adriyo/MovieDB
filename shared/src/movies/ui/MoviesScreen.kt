package movies.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.adriyoutomo.moviedb.resources.*
import core.widget.ErrorCard
import core.widget.MovieAppBar
import movies.domain.Movie
import movies.ui.widget.MovieCard
import org.jetbrains.compose.resources.stringResource

@Composable
fun MoviesScreen(
    viewModel: MoviesViewModel,
    onBackClick: () -> Unit,
    onMovieClick: (Movie) -> Unit,
) {
    Scaffold(
        topBar = {
            MovieAppBar(
                title = stringResource(Res.string.discover_movies),
                onBackClick = onBackClick
            )
        },
    ) { paddingValues ->
        val title by viewModel.genreName.collectAsStateWithLifecycle()
        val secureBaseUrl by viewModel.secureBaseUrl.collectAsStateWithLifecycle()
        val movies = viewModel.movies.collectAsLazyPagingItems()

        val isLoading = movies.loadState.refresh is LoadState.Loading && movies.itemCount == 0
        val error = if (movies.loadState.refresh is LoadState.Error && movies.itemCount == 0) {
            (movies.loadState.refresh as? LoadState.Error)?.error?.message
        } else null
        val isAppending = movies.loadState.append is LoadState.Loading
        val appendError = if (movies.loadState.append is LoadState.Error) {
            (movies.loadState.append as? LoadState.Error)?.error?.message
        } else null
        val endReached = movies.loadState.append.endOfPaginationReached && movies.itemCount > 0

        MoviesContent(
            modifier = Modifier.padding(paddingValues),
            title = title,
            lazyPagingItems = movies,
            isLoading = isLoading,
            error = error,
            isAppending = isAppending,
            appendError = appendError,
            endReached = endReached,
            secureBaseUrl = secureBaseUrl,
            onMovieClick = onMovieClick,
            onRetry = { movies.retry() },
            onRefresh = { movies.refresh() },
        )
    }
}

@Composable
fun MoviesContent(
    modifier: Modifier = Modifier,
    title: String = "",
    movies: List<Movie> = emptyList(),
    lazyPagingItems: LazyPagingItems<Movie>? = null,
    isLoading: Boolean = false,
    error: String? = null,
    isAppending: Boolean = false,
    appendError: String? = null,
    endReached: Boolean = false,
    secureBaseUrl: String = "",
    onMovieClick: (Movie) -> Unit = {},
    onRetry: () -> Unit = {},
    onRefresh: () -> Unit = {},
) {
    LazyVerticalGrid(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        columns = GridCells.Fixed(3),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Text(
                text = title,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
        }
        item(span = { GridItemSpan(maxLineSpan) }) {
            Spacer(modifier = Modifier.height(12.dp))
        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(20.dp)
                        .background(MaterialTheme.colorScheme.primary)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(Res.string.movies),
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = stringResource(Res.string.by_popularity_desc),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }


        when {
            isLoading ->
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) { CircularProgressIndicator(color = MaterialTheme.colorScheme.primary) }
                }

            error != null ->
                item(span = { GridItemSpan(maxLineSpan) }) {
                    val apiMessage = error
                    ErrorCard(
                        iconText = stringResource(Res.string.connection_issue),
                        title = stringResource(Res.string.could_not_load_movies),
                        message = apiMessage,
                        button = stringResource(Res.string.try_again),
                        onButtonClick = onRefresh
                    )
                }

            (lazyPagingItems?.itemCount ?: movies.size) == 0 ->
                item(span = { GridItemSpan(maxLineSpan) }) {
                    ErrorCard(
                        iconText = stringResource(Res.string.no_results),
                        title = stringResource(Res.string.no_movies_found),
                        message = stringResource(Res.string.no_movies_message),
                        button = stringResource(Res.string.browse_genres_button),
                        onButtonClick = onRetry
                    )
                }

            else -> {
                items(lazyPagingItems?.itemCount ?: movies.size) { index ->
                    val movie =
                        (lazyPagingItems?.get(index) ?: movies.getOrNull(index))
                            ?: return@items
                    MovieCard(
                        movie = movie,
                        imageBaseUrl = secureBaseUrl,
                        onClick = { onMovieClick(movie) })
                }
                item(span = { GridItemSpan(maxLineSpan) }) {
                    when {
                        isAppending -> {
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CircularProgressIndicator(
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .height(20.dp)
                                        .width(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = stringResource(Res.string.loading_more_movies),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }

                        appendError != null -> {
                            Spacer(modifier = Modifier.height(8.dp))
                            ErrorCard(
                                title = stringResource(Res.string.could_not_load_more_movies),
                                message = appendError,
                                button = stringResource(Res.string.try_again),
                                onButtonClick = onRetry
                            )
                        }

                        else -> {
                            if (endReached && movies.isNotEmpty()) {
                                Text(
                                    text = stringResource(Res.string.no_more_movies),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}