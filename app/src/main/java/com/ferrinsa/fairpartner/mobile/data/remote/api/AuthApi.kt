package com.ferrinsa.fairpartner.mobile.data.remote.api

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.LoginRequestDto
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.LoginResponseDto
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestDto): LoginResponseDto

}
