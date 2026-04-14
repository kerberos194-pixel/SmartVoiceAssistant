package com.smarthome.voiceassistant.domain.model

sealed class CommandResult {
    data class Success(val message: String, val device: Device? = null) : CommandResult()
    data class Error(val message: String) : CommandResult()
}
