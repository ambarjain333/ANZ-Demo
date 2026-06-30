package com.anz.anzdemo.domain

import java.io.Serializable

data class User(
    val id: Int,
    val name: String,
    val username: String,
    val email: String,
    val phone: String,
    val company: String,
    val address: String,
    val state: String,
    val country: String,
    val zip: String,
    val photoUrl: String?
) : Serializable
