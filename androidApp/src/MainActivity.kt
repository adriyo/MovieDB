package com.adriyoutomo.moviedb

import App
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory

class MainActivity : ComponentActivity() {

    private val appContainer
        get() = (application as MovieDbApp).appContainer

    private val splashViewModel: SplashViewModel by viewModels {
        viewModelFactory {
            initializer<SplashViewModel> { SplashViewModel(appContainer.configurationRepository) }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        splashScreen.setKeepOnScreenCondition { !splashViewModel.isReady.value }
        setContent {
            App(appContainer = appContainer)
        }
    }
}

