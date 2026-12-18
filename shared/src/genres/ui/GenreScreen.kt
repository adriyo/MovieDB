package genres.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import com.adriyoutomo.moviedb.resources.*
import core.widget.ErrorCard
import core.widget.MovieAppBar
import genres.domain.Genre
import org.jetbrains.compose.resources.stringResource


@Composable
fun GenreScreen(
    viewModel: GenreViewModel,
    onGenreClick: (Genre) -> Unit,
) {
    val genres by viewModel.genres.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()
    Scaffold(
        topBar = {
            MovieAppBar(
                title = stringResource(Res.string.app_name)
            )
        },
    ) { paddingValues ->
        GenreContent(
            modifier = Modifier.padding(paddingValues),
            genres = genres,
            isLoading = isLoading,
            error = error,
            onGenreClick = onGenreClick,
            onRetry = viewModel::retry
        )
    }
}

@Composable
fun GenreContent(
    modifier: Modifier = Modifier,
    genres: List<Genre>,
    isLoading: Boolean,
    error: String?,
    onRetry: () -> Unit = {},
    onGenreClick: (Genre) -> Unit = {}
) {
    LazyVerticalGrid(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        columns = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Text(
                text = stringResource(Res.string.browse_genres),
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
                    text = stringResource(Res.string.movie_genres),
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = stringResource(Res.string.genres_count_val, genres.size),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }

        when {
            isLoading ->
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center,
                    ) {
                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                }

            error != null ->
                item(span = { GridItemSpan(maxLineSpan) }) {
                    ErrorCard(
                        iconText = stringResource(Res.string.connection_issue),
                        title = stringResource(Res.string.could_not_load_genres),
                        message = error,
                        button = stringResource(Res.string.try_again),
                        onButtonClick = onRetry
                    )
                }

            genres.isEmpty() ->
                item(span = { GridItemSpan(maxLineSpan) }) {
                    ErrorCard(
                        iconText = stringResource(Res.string.connection_issue),
                        title = stringResource(Res.string.could_not_load_genres),
                        message = stringResource(Res.string.no_genres_message),
                        button = stringResource(Res.string.try_again),
                        onButtonClick = onRetry
                    )
                }

            else -> items(genres) { genre ->
                GenreItem(
                    genre = genre,
                    onClick = {
                        onGenreClick(genre)
                    }
                )
            }

        }
    }
}
