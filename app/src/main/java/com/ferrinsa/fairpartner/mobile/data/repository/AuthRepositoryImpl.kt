package com.ferrinsa.fairpartner.mobile.data.repository

import com.ferrinsa.fairpartner.mobile.data.remote.api.AuthApi
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.auth.LoginRequestDto
import com.ferrinsa.fairpartner.mobile.data.remote.mappers.toUser
import com.ferrinsa.fairpartner.mobile.domain.model.User
import com.ferrinsa.fairpartner.mobile.domain.repository.AuthRepository

class AuthRepositoryImpl(private val authApi: AuthApi) : AuthRepository {

    override suspend fun login(email: String, password: String): User {
        val loginResponseDto = authApi.login(LoginRequestDto(email, password))
        return loginResponseDto.toUser()
    }

}