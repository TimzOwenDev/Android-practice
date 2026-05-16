package com.timzowen.androidpractice.ui

import android.R
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.timzowen.androidpractice.data.UserRepository
import com.timzowen.androidpractice.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException

class UserViewModel(
    val userRepository: UserRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(UserUiState())
    val uiState = _uiState.asStateFlow()

    init {
        fetchUsers()
    }

    fun addUsers(name: String, email: String) {
        if (name.isBlank() || email.isBlank()) return
        val newUser = User(
            userId = uiState.value.users.size + 1,
            userName = name,
            email = email
        )
        _uiState.update { currentState ->
            currentState.copy(
                users = currentState.users + newUser
            )
        }
    }

    fun fetchUsers() {
        viewModelScope.launch {
            try {
                val users = userRepository.getUsers()
                _uiState.update {
                    it.copy(
                        errorMessage = null,
                        users = users,
                        isLoading = false
                    )
                }
            } catch (e: IOException) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message
                    )
                }
            }
        }

    }
}