package movies.domain

import genres.domain.Genre
import movies.data.ProductionCompanyResponse
import movies.data.ProductionCountryResponse


data class MovieDetail(
    val adult: Boolean = false,
    val backdropPath: String = "",
    val belongsToCollection: BelongsToCollection = BelongsToCollection(),
    val budget: Long = 0L,
    val genres: List<Genre> = emptyList(),
    val homepage: String = "",
    val id: Int = 0,
    val imdbId: String = "",
    val originCountry: List<String> = emptyList(),
    val originalLanguage: String = "",
    val originalTitle: String = "",
    val overview: String = "",
    val popularity: Double = 0.0,
    val posterPath: String = "",
    val productionCompanies: List<ProductionCompanyResponse> = emptyList(),
    val productionCountries: List<ProductionCountryResponse> = emptyList(),
    val releaseDate: String = "",
    val revenue: Long = 0L,
    val runtime: Int = 0,
    val spokenLanguages: List<SpokenLanguage> = emptyList(),
    val status: String = "",
    val tagline: String = "",
    val title: String = "",
    val video: Boolean = false,
    val voteAverage: Double = 0.0,
    val voteCount: Int = 0,
)