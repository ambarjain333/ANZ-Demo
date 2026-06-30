package com.anz.anzdemo.data

import retrofit2.http.GET

interface UserService {
    @GET("users")
    suspend fun getUsers(): List<UserDto>
}
