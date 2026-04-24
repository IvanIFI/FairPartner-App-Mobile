package com.ferrinsa.fairpartner.mobile.data.remote.mappers

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.auth.UserResponseDto
import com.ferrinsa.fairpartner.mobile.domain.model.User

fun UserResponseDto.toDomain(): User {
    return User(
        id = id,
        name = name,
        email = email,
        roles = roles,
        token = ""
    )
}