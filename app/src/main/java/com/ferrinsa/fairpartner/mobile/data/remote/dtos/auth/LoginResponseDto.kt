package com.ferrinsa.fairpartner.mobile.data.remote.dtos.auth

data class LoginResponseDto(
    val id: Long,
    val name: String,
    val email: String,
    val roles: List<String>,
    val token: String
)