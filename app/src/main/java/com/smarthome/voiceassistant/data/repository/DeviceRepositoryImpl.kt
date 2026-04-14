package com.smarthome.voiceassistant.data.repository

import com.smarthome.voiceassistant.data.local.AppDatabase
import com.smarthome.voiceassistant.data.local.DeviceEntity
import com.smarthome.voiceassistant.data.remote.TPLinkProtocol
import com.smarthome.voiceassistant.domain.model.*
import com.smarthome.voiceassistant.domain.repository.DeviceRepository
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DeviceRepositoryImpl @Inject constructor(
    private val database: AppDatabase,
    private val tplinkProtocol: TPLinkProtocol
) : DeviceRepository {
    
    private val gson = Gson()
    
    override fun getDevices(): Flow<List<Device>> {
        return database.deviceDao().getAllDevices().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override suspend fun turnOn(deviceId: String): CommandResult {
        val device = database.deviceDao().getDeviceById(deviceId)
            ?: return CommandResult.Error("Device not found")
        
        val ip = device.ipAddress ?: return CommandResult.Error("No IP")
        val command = """{"system":{"set_relay_state":{"state":1}}}"""
        val success = tplinkProtocol.sendCommand(ip, command)
        
        return if (success) {
            CommandResult.Success("Turned on ${device.name}")
        } else {
            CommandResult.Error("Failed to turn on")
        }
    }
    
    override suspend fun turnOff(deviceId: String): CommandResult {
        val device = database.deviceDao().getDeviceById(deviceId)
            ?: return CommandResult.Error("Device not found")
        
        val ip = device.ipAddress ?: return CommandResult.Error("No IP")
        val command = """{"system":{"set_relay_state":{"state":0}}}"""
        val success = tplinkProtocol.sendCommand(ip, command)
        
        return if (success) {
            CommandResult.Success("Turned off ${device.name}")
        } else {
            CommandResult.Error("Failed to turn off")
        }
    }
    
    override suspend fun discoverDevices(): List<Device> {
        return emptyList()
    }
    
    private fun DeviceEntity.toDomain() = Device(
        id = id, name = name, type = DeviceType.valueOf(type),
        room = room, isOn = isOn, brightness = brightness,
        ipAddress = ipAddress, manufacturer = manufacturer
    )
}
