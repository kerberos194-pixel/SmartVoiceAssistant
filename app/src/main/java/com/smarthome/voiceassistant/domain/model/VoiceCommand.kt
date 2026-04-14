package com.smarthome.voiceassistant.domain.model

data class VoiceCommand(
    val action: CommandAction,
    val targetDevice: String?,
    val targetRoom: String?,
    val value: Int?,
    val rawText: String
)

enum class CommandAction { TURN_ON, TURN_OFF, SET_BRIGHTNESS, STATUS, UNKNOWN }
