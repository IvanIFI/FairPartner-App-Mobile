package com.ferrinsa.fairpartner.mobile.data.remote.dtos.settlement

data class NewSettlementRequestDto(
    val expenseGroupId: Long,
    val toUserId: Long,
    val amount: Double
)