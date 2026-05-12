package com.siridhanyahub.presentation.ai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.siridhanyahub.domain.repository.AIRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val aiRepository: AIRepository
) : ViewModel() {

    private val _chatHistory = MutableStateFlow<List<ChatMessage>>(
        listOf(ChatMessage("Hello! I am your Siri-Dhanya AI Assistant. How can I help you with millets today?", isUser = false))
    )
    val chatHistory = _chatHistory.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun sendMessage(message: String) {
        if (message.isBlank()) return

        val userMessage = ChatMessage(message, isUser = true)
        _chatHistory.value += userMessage

        viewModelScope.launch {
            _isLoading.value = true
            aiRepository.getChatResponse(message).collect { response ->
                val aiMessage = ChatMessage(response, isUser = false)
                _chatHistory.value += aiMessage
                _isLoading.value = false
            }
        }
    }
}

data class ChatMessage(
    val content: String,
    val isUser: Boolean
)
