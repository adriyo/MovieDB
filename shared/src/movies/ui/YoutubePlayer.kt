package movies.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun YoutubePlayer(
    videoId: String,
    modifier: Modifier,
    thumbnailPath: String?,
)