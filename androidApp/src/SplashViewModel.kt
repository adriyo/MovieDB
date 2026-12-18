package com.adriyoutomo.moviedb

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import configuration.domain.IConfigurationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SplashViewModel(
    private val repository: IConfigurationRepository
) : ViewModel() {

    private val _isReady = MutableStateFlow(false)
    val isReady = _isReady.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                repository.getConfiguration()
            } catch (_: Exception) {
            } finally {
                _isReady.value = true
            }
        }
    }

}