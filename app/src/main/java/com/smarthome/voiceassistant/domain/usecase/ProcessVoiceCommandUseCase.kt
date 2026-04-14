package com.smarthome.voiceassistant.domain.usecase

import com.smarthome.voiceassistant.domain.model.*
import com.smarthome.voiceassistant.domain.repository.DeviceRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class ProcessVoiceCommandUseCase @Inject constructor(
    private val deviceRepository: DeviceRepository
) {
    suspend operator fun invoke(text: String): CommandResult {
        val normalizedText = text.lowercase().trim()
        val action = when {
            normalizedText.contains("enciende") || normalizedText.contains("turn on") -> CommandAction.TURN_ON
            normalizedText.contains("apaga") || normalizedText.contains("turn off") -> CommandAction.TURN_OFF
            normalizedText.contains("estado") || normalizedText.contains("status") -> CommandAction.STATUS
            else -> CommandAction.UNKNOWN
        }
        
        if (action == CommandAction.UNKNOWN) {
            return CommandResult.Error("Command not recognized")
        }
        
        val devices = deviceRepository.getDevices().first()
        val device = devices.firstOrNull() ?: return CommandResult.Error("No devices found")
        
        return when (action) {
            CommandAction.TURN_ON -> deviceRepository.turnOn(device.id)
            CommandAction.TURN_OFF -> deviceRepository.turnOff(device.id)
            CommandAction.STATUS -> CommandResult.Success("${device.name} is ${if (device.isOn) "on" else "off"}")
            else -> CommandResult.Error("Unknown command")
        }
    }
}
