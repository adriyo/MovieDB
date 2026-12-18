package movies.data


import kotlinx.serialization.Serializable

@Serializable
data class ProductionCompanyResponse(
    val id: Int,
    val logoPath: String?,
    val name: String?,
    val originCountry: String?
)