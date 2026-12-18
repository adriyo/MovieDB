package reviews.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.adriyoutomo.moviedb.resources.*
import core.widget.ErrorCard
import core.widget.MovieAppBar
import org.jetbrains.compose.resources.stringResource
import reviews.domain.Review
import reviews.ui.widget.ReviewCard

@Composable
fun ReviewsScreen(
    onBackClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: ReviewsViewModel,
) {
    val reviews = viewModel.reviews.collectAsLazyPagingItems()
    val movie by viewModel.movie.collectAsStateWithLifecycle()

    val isLoading = reviews.loadState.refresh is LoadState.Loading && reviews.itemCount == 0
    val error = if (reviews.loadState.refresh is LoadState.Error && reviews.itemCount == 0) {
        (reviews.loadState.refresh as? LoadState.Error)?.error?.message
    } else null
    val reviewList = (0 until reviews.itemCount).mapNotNull { reviews[it] }
    val isAppending = reviews.loadState.append is LoadState.Loading
    val appendError = if (reviews.loadState.append is LoadState.Error) {
        (reviews.loadState.append as? LoadState.Error)?.error?.message
    } else null

    Scaffold(
        topBar = {
            MovieAppBar(
                title = stringResource(Res.string.user_reviews),
                onBackClick = onBackClick,
            )
        }
    ) { paddingValues ->
        ReviewsContent(
            movieTitle = movie.title,
            reviews = reviewList,
            isLoading = isLoading,
            error = error,
            isAppending = isAppending,
            appendError = appendError,
            onRetry = { reviews.retry() },
            onRefresh = { reviews.refresh() },
            modifier = modifier.padding(paddingValues)
        )
    }

}

@Composable
fun ReviewsContent(
    modifier: Modifier = Modifier,
    movieTitle: String? = null,
    reviews: List<Review> = emptyList(),
    isLoading: Boolean = false,
    error: String? = null,
    isAppending: Boolean = false,
    appendError: String? = null,
    onBack: () -> Unit = {},
    onRetry: () -> Unit = {},
    onRefresh: () -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        if (movieTitle != null) {
            Text(
                text = movieTitle,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
        when {
            isLoading -> {
                Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator(color = MaterialTheme.colorScheme.primary) }
            }

            error != null -> {
                ErrorCard(
                    iconText = stringResource(Res.string.connection_issue),
                    title = stringResource(Res.string.could_not_load_reviews),
                    message = error,
                    button = stringResource(Res.string.try_again),
                    onButtonClick = onRefresh
                )
            }

            reviews.isEmpty() -> {
                ErrorCard(
                    iconText = stringResource(Res.string.no_reviews_yet),
                    title = stringResource(Res.string.nothing_to_read),
                    message = stringResource(Res.string.no_reviews_message),
                    button = stringResource(Res.string.back_to_movie),
                    onButtonClick = onBack
                )
            }

            else -> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(reviews.size) { index ->
                        ReviewCard(review = reviews[index])
                    }
                    when {
                        isAppending -> item {
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                            }
                        }

                        appendError != null -> item {
                            Button(
                                onClick = onRetry,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                )
                            ) {
                                Text(stringResource(Res.string.try_again))
                            }
                        }

                        else -> {}
                    }
                }
            }
        }
    }
}
