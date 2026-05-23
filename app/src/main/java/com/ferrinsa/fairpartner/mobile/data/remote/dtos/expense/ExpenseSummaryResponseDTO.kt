package com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense

import com.ferrinsa.fairpartner.mobile.domain.model.Payer

data class ExpenseSummaryResponseDTO(
    val id: Long,
    val name: String,
    val description: String?,
    val icon: String?,
    val createdDate: String,
    val amount: Double,
    val payer: PayerDto
)