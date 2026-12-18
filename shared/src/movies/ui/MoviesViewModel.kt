package movies.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import configuration.domain.IConfigurationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import movies.data.MoviesPagingSource
import movies.domain.IMoviesRepository
import movies.domain.Movie

class MoviesViewModel(
    genreName: String,
    genreId: Int,
    private val repository: IMoviesRepository,
    configurationRepository: IConfigurationRepository,
) : ViewModel() {

    val movies: Flow<PagingData<Movie>> = Pager(
        config = PagingConfig(pageSize = 20, enablePlaceholders = false),
        pagingSourceFactory = {
            MoviesPagingSource(
                repository = repository,
                genreId = genreId,
            )
        }
    ).flow.cachedIn(viewModelScope)

    private val _genreName = MutableStateFlow(genreName)
    val genreName: StateFlow<String> = _genreName.asStateFlow()

    val secureBaseUrl: StateFlow<String> = configurationRepository.secureBaseUrl
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ""
        )
}