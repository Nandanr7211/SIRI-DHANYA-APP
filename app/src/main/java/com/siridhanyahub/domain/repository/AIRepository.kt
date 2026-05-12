package com.siridhanyahub.domain.repository

import kotlinx.coroutines.flow.Flow

interface AIRepository {
    fun getChatResponse(prompt: String): Flow<String>
}
