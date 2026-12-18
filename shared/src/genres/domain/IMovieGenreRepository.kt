package genres.domain


interface IMovieGenreRepository {
    suspend fun getGenres(): List<Genre>
}