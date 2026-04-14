package com.smarthome.voiceassistant.domain.model

data class Device(
    val id: String,
    val name: String,
    val type: DeviceType,
    val room: String?,
    val isOn: Boolean,
    val brightness: Int? = null,
    val ipAddress: String? = null,
    val manufacturer: String = "Generic"
)

enum class DeviceType { LIGHT, SWITCH, PLUG, THERMOSTAT, UNKNOWN }
