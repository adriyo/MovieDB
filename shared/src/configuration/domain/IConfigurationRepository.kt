package configuration.domain

import kotlinx.coroutines.flow.Flow

interface IConfigurationRepository {
    val secureBaseUrl: Flow<String>
    suspend fun getConfiguration()
}