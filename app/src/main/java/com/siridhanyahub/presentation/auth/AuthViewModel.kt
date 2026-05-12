package com.siridhanyahub.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.siridhanyahub.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _authState = MutableSharedFlow<AuthResult>()
    val authState = _authState.asSharedFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val result = authRepository.login(email, password)
            if (result.isSuccess) {
                _authState.emit(AuthResult.Success)
            } else {
                _authState.emit(AuthResult.Error(result.exceptionOrNull()?.message ?: "Login failed"))
            }
        }
    }

    fun signup(name: String, email: String, password: String) {
        viewModelScope.launch {
            val result = authRepository.signup(name, email, password)
            if (result.isSuccess) {
                _authState.emit(AuthResult.Success)
            } else {
                _authState.emit(AuthResult.Error(result.exceptionOrNull()?.message ?: "Signup failed"))
            }
        }
    }
}

sealed class AuthResult {
    object Success : AuthResult()
    data class Error(val message: String) : AuthResult()
}
