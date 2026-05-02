package com.ferrinsa.fairpartner.mobile.domain.model

data class Expense(
    val id: Long,
    val name: String,
    val description: String?,
    val icon: String?,
    val createdDate: String,
    val amount: Double
)

data class ExpenseDetail(
    val id: Long,
    val name: String,
    val description: String?,
    val icon: String?,
    val createdDate: String,
    val amount: Double,
    val payerId: Long,
    val expenseShares: List<ExpenseShareDetail>
)

data class ExpenseShareDetail(
    val userId: Long,
    val email: String,
    val amount: Double
)