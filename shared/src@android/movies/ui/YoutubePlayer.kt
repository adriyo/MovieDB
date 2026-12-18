package movies.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView

@Composable
actual fun YoutubePlayer(
    videoId: String,
    modifier: Modifier,
    thumbnailPath: String?,
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    AndroidView(
        factory = { context ->
           YouTubePlayerView(context).apply {
               lifecycleOwner.lifecycle.addObserver(this)
               addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
                   override fun onReady(youTubePlayer: YouTubePlayer) {
                       youTubePlayer.loadVideo(videoId, 0f)
                   }
               })
           }
        },
        modifier = modifier,
    )
}
