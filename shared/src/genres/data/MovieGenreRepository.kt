package genres.data

import genres.domain.Genre
import genres.domain.IMovieGenreRepository

class MovieGenreRepository(private val apiService: GenreApiService) : IMovieGenreRepository {

    override suspend fun getGenres(): List<Genre> {
        return apiService.getGenres().genres.map {
            it.toGenre()
        }
    }

    private fun GenreResponse.toGenre(): Genre = Genre(
        id = id,
        name = name,
    )
}