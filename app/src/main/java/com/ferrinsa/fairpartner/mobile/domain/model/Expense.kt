package com.ferrinsa.fairpartner.mobile.domain.model

data class Expense(
    val id: Long,
    val name: String,
    val description: String?,
    val icon: String?,
    val createdDate: String,
    val amount: Double
)
