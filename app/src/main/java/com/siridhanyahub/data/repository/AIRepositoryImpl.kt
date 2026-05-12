package com.siridhanyahub.data.repository

import com.google.ai.client.generativeai.GenerativeModel
import com.siridhanyahub.domain.repository.AIRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AIRepositoryImpl @Inject constructor(
    private val generativeModel: GenerativeModel
) : AIRepository {

    override fun getChatResponse(prompt: String): Flow<String> = flow {
        try {
            val response = generativeModel.generateContent(prompt)
            emit(response.text ?: "No response from AI.")
        } catch (e: Exception) {
            emit("Error: ${e.localizedMessage}")
        }
    }
}
