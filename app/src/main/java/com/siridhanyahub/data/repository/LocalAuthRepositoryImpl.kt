package com.siridhanyahub.data.repository

import com.siridhanyahub.data.local.UserDao
import com.siridhanyahub.data.local.entity.UserEntity
import com.siridhanyahub.domain.model.User
import com.siridhanyahub.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class LocalAuthRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : AuthRepository {

    override suspend fun login(email: String, password: String): Result<Unit> {
        val user = userDao.getUserByEmail(email)
        return if (user != null && user.password == password) {
            userDao.setLoginStatus(email, true)
            Result.success(Unit)
        } else {
            Result.failure(Exception("Invalid email or password"))
        }
    }

    override suspend fun signup(name: String, email: String, password: String): Result<Unit> {
        return try {
            val existing = userDao.getUserByEmail(email)
            if (existing != null) return Result.failure(Exception("User already exists"))
            
            val newUser = UserEntity(email, name, password)
            userDao.registerUser(newUser)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logout() {
        userDao.logoutAll()
    }

    override fun getCurrentUser(): Flow<User?> {
        return userDao.getLoggedInUser().map { entity ->
            entity?.let { User(it.email, it.name, it.email) }
        }
    }
}
