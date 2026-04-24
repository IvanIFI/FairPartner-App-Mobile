package com.ferrinsa.fairpartner.mobile.data.remote.mappers

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.balance.ExpensesAndBalanceResponseDto
import com.ferrinsa.fairpartner.mobile.domain.model.ExpensesAndBalance

fun ExpensesAndBalanceResponseDto.toDomain(): ExpensesAndBalance {
    return ExpensesAndBalance(
        expenses = expenses.map { it.toDomain() },
        balances = balances.map { it.toDomain() }
    )
}