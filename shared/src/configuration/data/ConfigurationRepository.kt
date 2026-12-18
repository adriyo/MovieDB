package configuration.data

import configuration.domain.IConfigurationRepository
import kotlinx.coroutines.flow.Flow

class ConfigurationRepository(
    private val apiService: ConfigurationApiService,
    private val dataStoreConfiguration: DataStoreConfiguration
) : IConfigurationRepository {

    override val secureBaseUrl: Flow<String> = dataStoreConfiguration.secureBaseUrl

    override suspend fun getConfiguration() {
        val response = apiService.getConfiguration()
        val url = response.images.secureBaseUrl
        if (url.isNotEmpty()) {
            dataStoreConfiguration.saveSecureBaseUrl(url)
        }
    }


}