package com.smarthome.voiceassistant.service

import android.content.Context
import com.smarthome.voiceassistant.domain.model.CommandResult
import com.smarthome.voiceassistant.domain.usecase.ProcessVoiceCommandUseCase
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VoiceCommandHandler @Inject constructor(
    @ApplicationContext private val context: Context,
    private val processVoiceCommandUseCase: ProcessVoiceCommandUseCase
) {
    private val scope = CoroutineScope(Dispatchers.Main)
    
    interface Listener {
        fun onResult(result: CommandResult)
    }
    
    var listener: Listener? = null
    
    fun processCommand(text: String) {
        scope.launch {
            val result = processVoiceCommandUseCase(text)
            listener?.onResult(result)
        }
    }
}
