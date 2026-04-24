package com.ferrinsa.fairpartner.mobile.data.remote.dtos.balance

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense.ExpenseSummaryResponseDTO

data class ExpensesAndBalanceResponseDto(
    val expenses: List<ExpenseSummaryResponseDTO>,
    val balances: List<BalanceResponseDto>
)