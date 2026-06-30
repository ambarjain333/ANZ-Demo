package com.anz.anzdemo.data

import com.anz.anzdemo.domain.User
import com.anz.anzdemo.domain.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class UserRepositoryImpl(private val userService: UserService) : UserRepository {
    override fun getUsers(): Flow<List<User>> = flow {
        val users = userService.getUsers().map { it.toDomain() }
        emit(users)
    }
}
