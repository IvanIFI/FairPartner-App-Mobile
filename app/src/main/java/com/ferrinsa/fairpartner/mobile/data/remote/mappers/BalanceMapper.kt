package com.ferrinsa.fairpartner.mobile.data.remote.mappers

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.balance.BalanceResponseDto
import com.ferrinsa.fairpartner.mobile.domain.model.Balance

fun BalanceResponseDto.toDomain(): Balance {
    return Balance(
        user = user.toDomain(),
        balance = balance
    )
}