package movies.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.adriyoutomo.moviedb.resources.*
import core.widget.ErrorCard
import core.widget.MovieAppBar
import movies.domain.Movie
import movies.domain.Video
import org.jetbrains.compose.resources.stringResource

@Composable
fun VideosScreen(
    onBackClick: () -> Unit = {},
    viewModel: VideosViewModel,
    modifier: Modifier = Modifier,
) {
    val videos by viewModel.videos.collectAsStateWithLifecycle()
    val selectedVideo by viewModel.selectedVideo.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()
    val movie by viewModel.movie.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            MovieAppBar(
                title = stringResource(Res.string.videos),
                onBackClick = onBackClick,
            )
        }
    ) { innerPadding ->
        VideosContent(
            isLoading = isLoading,
            error = error,
            movie = movie,
            videos = videos,
            selectedVideo = selectedVideo,
            onVideoSelected = viewModel::selectVideo,
            onRetry = viewModel::retry,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun VideosContent(
    isLoading: Boolean,
    error: String?,
    movie: Movie? = null,
    videos: List<Video> = emptyList(),
    onRetry: () -> Unit = {},
    modifier: Modifier = Modifier,
    selectedVideo: Video? = null,
    onVideoSelected: ((Video) -> Unit)? = {},
) {
    val uriHandler = LocalUriHandler.current
    val movieTitle = movie?.title
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (movieTitle != null) {
            Text(
                text = movieTitle,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
        when {
            isLoading -> Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator(color = MaterialTheme.colorScheme.primary) }

            error != null -> ErrorCard(
                iconText = stringResource(Res.string.connection_issue),
                title = stringResource(Res.string.could_not_load_videos),
                message = error,
                button = stringResource(Res.string.try_again),
                onButtonClick = onRetry
            )

            selectedVideo == null -> ErrorCard(
                title = stringResource(Res.string.video_unavailable),
                message = stringResource(Res.string.could_not_load_videos),
                button = stringResource(Res.string.back_to_movie),
                onButtonClick = onRetry
            )

            else -> {
                key(selectedVideo.id) {
                    YoutubePlayer(
                        videoId = selectedVideo.key,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f),
                        thumbnailPath = movie?.backdropPath
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .width(4.dp)
                            .height(20.dp)
                            .background(MaterialTheme.colorScheme.primary)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = selectedVideo.name,
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(Res.string.youtube),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { uriHandler.openUri("https://www.youtube.com/watch?v=${selectedVideo.key}") },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(Res.string.open_in_youtube),
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(videos.size) { index ->
                        val video = videos[index]
                        val isSelected = video.id == selectedVideo.id
                        Text(
                            text = video.name,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onBackground
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(MaterialTheme.colorScheme.surface)
                                .clickable { onVideoSelected?.invoke(video) }
                                .padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}