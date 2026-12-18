package com.adriyoutomo.moviedb

import android.app.Application
import configuration.data.DataStoreConfiguration
import configuration.data.createDataStore
import core.AppContainer
import core.network.ApiClient
import core.network.AppEnvironment
import core.network.AppJson
import java.io.File

class MovieDbApp : Application() {

    val appContainer: AppContainer by lazy {
        AppContainer(
            apiClient = ApiClient(appEnvironment = AppEnvironment, json = AppJson),
            dataStoreConfiguration = DataStoreConfiguration(
                createDataStore { File(filesDir, "app_config.preferences_pb").absolutePath }
            )
        )
    }
}