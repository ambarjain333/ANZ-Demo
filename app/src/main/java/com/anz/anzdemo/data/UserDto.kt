package com.anz.anzdemo.data

import com.anz.anzdemo.domain.User

data class UserDto(
    val id: Int?,
    val name: String?,
    val username: String?,
    val email: String?,
    val phone: String?,
    val company: String?,
    val address: String?,
    val state: String?,
    val country: String?,
    val zip: String?,
    val photo: String?
)

fun UserDto.toDomain() = User(
    id = id ?: 0,
    name = name ?: "Unknown",
    username = username ?: "N/A",
    email = email ?: "N/A",
    phone = phone ?: "N/A",
    company = company ?: "N/A",
    address = address ?: "N/A",
    state = state ?: "N/A",
    country = country ?: "N/A",
    zip = zip ?: "N/A",
    photoUrl = photo
)
