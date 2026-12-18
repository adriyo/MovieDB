package configuration.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.map
import okio.Path.Companion.toPath

fun createDataStore(producePath: () -> String): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(
        produceFile = { producePath().toPath() }
    )


class DataStoreConfiguration(
    private val dataStore: DataStore<Preferences>
) {
    private val key = stringPreferencesKey("secure_base_url")

    val secureBaseUrl = dataStore.data.map { prefs ->
        prefs[key] ?: ""
    }

    suspend fun saveSecureBaseUrl(url: String) {
        dataStore.edit { prefs ->
            prefs[key] = url
        }
    }
}