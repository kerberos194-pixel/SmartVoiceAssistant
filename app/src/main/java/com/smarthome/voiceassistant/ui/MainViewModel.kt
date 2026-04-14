package com.smarthome.voiceassistant.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smarthome.voiceassistant.domain.model.CommandResult
import com.smarthome.voiceassistant.domain.model.Device
import com.smarthome.voiceassistant.domain.repository.DeviceRepository
import com.smarthome.voiceassistant.service.VoiceCommandHandler
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class UiState(
    val isListening: Boolean = false,
    val lastResult: String = "",
    val devices: List<Device> = emptyList()
)

@HiltViewModel
class MainViewModel @Inject constructor(
    private val deviceRepository: DeviceRepository,
    private val voiceHandler: VoiceCommandHandler
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()
    
    init {
        voiceHandler.listener = object : VoiceCommandHandler.Listener {
            override fun onResult(result: CommandResult) {
                _uiState.value = _uiState.value.copy(lastResult = when(result) {
                    is CommandResult.Success -> result.message
                    is CommandResult.Error -> "Error: ${result.message}"
                })
            }
        }
        loadDevices()
    }
    
    private fun loadDevices() {
        viewModelScope.launch {
            deviceRepository.getDevices().collect { devices ->
                _uiState.value = _uiState.value.copy(devices = devices)
            }
        }
    }
    
    fun discoverDevices() {
        viewModelScope.launch {
            deviceRepository.discoverDevices()
        }
    }
    
    fun processCommand(text: String) {
        voiceHandler.processCommand(text)
    }
}
