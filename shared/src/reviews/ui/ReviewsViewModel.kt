package reviews.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import movies.domain.IMoviesRepository
import movies.domain.Movie
import reviews.data.ReviewsPagingSource
import reviews.domain.Review

@OptIn(ExperimentalCoroutinesApi::class)
class ReviewsViewModel(
    private val repository: IMoviesRepository,
    initialMovie: Movie,
) : ViewModel() {

    private val retryTrigger = MutableStateFlow(0)

    val reviews: Flow<PagingData<Review>> = retryTrigger.flatMapLatest {
        Pager(
            config = PagingConfig(pageSize = 20, enablePlaceholders = false),
            pagingSourceFactory = {
                ReviewsPagingSource(
                    repository = repository,
                    movieId = initialMovie.id,
                )
            }
        ).flow
    }.cachedIn(viewModelScope)

    val movie = MutableStateFlow(initialMovie).asStateFlow()
}

