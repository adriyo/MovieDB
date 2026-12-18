package movies.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import configuration.domain.IConfigurationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import movies.domain.IMoviesRepository
import movies.domain.MovieDetail

class MovieDetailViewModel(
    private val repository: IMoviesRepository,
    configurationRepository: IConfigurationRepository,
    private val movieDetail: MovieDetail,
) : ViewModel() {


    private val _detail = MutableStateFlow<MovieDetail?>(null)
    val detail: StateFlow<MovieDetail?> = _detail

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    val secureBaseUrl: StateFlow<String> = configurationRepository.secureBaseUrl
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ""
        )

    init {
        load()
    }


    private fun load() {
        viewModelScope.launch {
            _detail.value = movieDetail
            _isLoading.value = true
            _error.value = null
            try {
                _detail.value = repository.getMovieDetail(movieDetail.id)
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }


    fun retry() = load()
}
