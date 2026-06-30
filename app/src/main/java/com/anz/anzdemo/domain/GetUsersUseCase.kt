package com.anz.anzdemo.domain

import kotlinx.coroutines.flow.Flow

class GetUsersUseCase(private val userRepository: UserRepository) {
    operator fun invoke(): Flow<List<User>> = userRepository.getUsers()
}
