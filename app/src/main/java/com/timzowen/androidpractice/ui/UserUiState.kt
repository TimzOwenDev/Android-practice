package com.timzowen.androidpractice.ui

import com.timzowen.androidpractice.model.User

data class UserUiState(
    val isLoading: Boolean = true,
    val users: List<User> = emptyList(),
    val errorMessage: String? = null
)