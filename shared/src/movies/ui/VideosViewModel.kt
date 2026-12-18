package movies.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import movies.domain.IMoviesRepository
import movies.domain.Movie
import movies.domain.Video


class VideosViewModel(
    private val repository: IMoviesRepository,
    private val initialMovie: Movie
) : ViewModel() {

    private val _videos = MutableStateFlow<List<Video>>(emptyList())
    val videos: StateFlow<List<Video>> = _videos

    private val _selectedVideoId = MutableStateFlow<String?>(null)

    private val _movieFlow = MutableStateFlow<Movie?>(null)
    val movie = _movieFlow.asStateFlow()

    val selectedVideo: StateFlow<Video?> =
        combine(_videos, _selectedVideoId) { videos, selectedId ->
            videos.firstOrNull { it.id == selectedId }
                ?: videos.firstOrNull {
                    it.site.equals("YouTube", true) && it.type.equals(
                        "Trailer",
                        true
                    )
                }
                ?: videos.firstOrNull { it.site.equals("YouTube", true) }
                ?: videos.firstOrNull()
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null
        )

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private fun load() {
        viewModelScope.launch {
            _movieFlow.value = initialMovie
            _isLoading.value = true
            _error.value = null
            _videos.value = emptyList()
            _selectedVideoId.value = null
            try {
                _videos.value = repository.getMovieVideos(initialMovie.id).results
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    init {
        load()
    }

    fun retry() = load()

    fun selectVideo(video: Video) {
        _selectedVideoId.value = video.id
    }
}
