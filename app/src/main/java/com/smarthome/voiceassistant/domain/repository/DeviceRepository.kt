package com.smarthome.voiceassistant.domain.repository

import com.smarthome.voiceassistant.domain.model.CommandResult
import com.smarthome.voiceassistant.domain.model.Device
import kotlinx.coroutines.flow.Flow

interface DeviceRepository {
    fun getDevices(): Flow<List<Device>>
    suspend fun turnOn(deviceId: String): CommandResult
    suspend fun turnOff(deviceId: String): CommandResult
    suspend fun discoverDevices(): List<Device>
}
