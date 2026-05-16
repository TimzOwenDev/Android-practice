package com.timzowen.androidpractice.di

import com.timzowen.androidpractice.data.UserRepository
import com.timzowen.androidpractice.ui.UserViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


val appModule = module {
    single { UserRepository() }
    viewModel { UserViewModel(get()) }
}