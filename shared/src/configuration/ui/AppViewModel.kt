package configuration.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import configuration.data.ConfigurationRepository
import kotlinx.coroutines.launch

class AppViewModel(
    private val configurationRepository: ConfigurationRepository
) : ViewModel() {

    init {
        viewModelScope.launch {
            configurationRepository.getConfiguration()
        }
    }

}