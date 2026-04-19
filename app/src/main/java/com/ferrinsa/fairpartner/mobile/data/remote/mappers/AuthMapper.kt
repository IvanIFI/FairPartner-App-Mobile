package com.ferrinsa.fairpartner.mobile.data.remote.mappers

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.auth.LoginResponseDto
import com.ferrinsa.fairpartner.mobile.domain.model.User

fun LoginResponseDto.toUser(): User {
    return User(
        id = id,
        name = name,
        email = email,
        roles = roles,
        token = token
    )
}
