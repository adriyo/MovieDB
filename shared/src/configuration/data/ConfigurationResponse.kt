package configuration.data

import kotlinx.serialization.Serializable

@Serializable
data class ConfigurationResponse(
    val images: ImageConfiguration = ImageConfiguration()
)

@Serializable
data class ImageConfiguration(
    val secureBaseUrl: String = ""
)
