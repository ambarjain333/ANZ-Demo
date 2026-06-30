package com.anz.anzdemo.feature.users

import com.anz.anzdemo.domain.GetUsersUseCase
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val usersModule = module {
    factory { GetUsersUseCase(get()) }
    viewModel { UserViewModel(get()) }
}
