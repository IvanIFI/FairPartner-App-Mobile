package com.ferrinsa.fairpartner.mobile.data.remote.dtos.balance

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.auth.UserResponseDto

data class BalanceResponseDto(
    val user: UserResponseDto,
    val balance: Double
)