package com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense

import com.ferrinsa.fairpartner.mobile.domain.model.Payer

data class ExpenseDetailResponseDto(
    val id: Long,
    val expenseGroupName: String,
    val categoryName: String,
    val creatorEmail: String,
    val name: String,
    val description: String?,
    val icon: String?,
    val createdDate: String,
    val amount: Double,
    val payer: PayerDto,
    val expenseShares: List<ExpenseShareResponseDto>
)
