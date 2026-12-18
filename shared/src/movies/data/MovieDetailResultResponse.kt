package movies.data

import genres.data.GenreResponse
import kotlinx.serialization.Serializable

@Serializable
data class MovieDetailResultResponse(
    val adult: Boolean?,
    val backdropPath: String?,
    val belongsToCollection: BelongsToCollectionResponse?,
    val budget: Long?,
    val genres: List<GenreResponse>?,
    val homepage: String?,
    val id: Int,
    val imdbId: String?,
    val originCountry: List<String>?,
    val originalLanguage: String?,
    val originalTitle: String?,
    val overview: String?,
    val popularity: Double?,
    val posterPath: String?,
    val productionCompanies: List<ProductionCompanyResponse>?,
    val productionCountries: List<ProductionCountryResponse>?,
    val releaseDate: String?,
    val revenue: Long?,
    val runtime: Int?,
    val spokenLanguages: List<SpokenLanguageResponse>?,
    val status: String?,
    val tagline: String?,
    val title: String?,
    val video: Boolean?,
    val voteAverage: Double?,
    val voteCount: Int?
)