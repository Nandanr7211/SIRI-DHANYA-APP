package com.siridhanyahub.domain.repository

import com.siridhanyahub.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<Unit>
    suspend fun signup(name: String, email: String, password: String): Result<Unit>
    suspend fun logout()
    fun getCurrentUser(): Flow<User?>
}
