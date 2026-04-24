package com.ferrinsa.fairpartner.mobile.data.remote.dtos.auth

data class UserResponseDto(
    val id: Long,
    val name: String,
    val email: String,
    val roles: List<String>
)