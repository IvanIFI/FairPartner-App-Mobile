package com.ferrinsa.fairpartner.mobile.domain.model

data class User(
    val id: Long,
    val name: String,
    val email: String,
    val roles: List<String>,
    val token: String
)