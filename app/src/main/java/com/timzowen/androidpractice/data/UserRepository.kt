package com.timzowen.androidpractice.data

import com.timzowen.androidpractice.model.User
import kotlinx.coroutines.delay

class UserRepository {
    suspend fun getUsers(): List<User> {

        delay(2000)

        return listOf(
            User(1, "Tim", "tim@gmail.com"),
            User(2, "Sarah", "sarah@gmail.com"),
            User(3, "Alex", "alex@gmail.com")
        )
    }
}