package configuration.data

import core.network.ApiClient

class ConfigurationApiService(
    private val apiClient: ApiClient
) {
    suspend fun getConfiguration() : ConfigurationResponse{
        return apiClient.get("/3/configuration")
    }
}