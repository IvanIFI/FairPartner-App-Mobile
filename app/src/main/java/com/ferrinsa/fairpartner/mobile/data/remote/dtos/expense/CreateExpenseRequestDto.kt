package com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense

data class CreateExpenseRequestDto(
    val expenseGroupId: Long,
    val categoryId: Long,
    val name: String,
    val description: String?,
    val icon: String?,
    val amount: Double,
    val payerUserId: Long,
    val expenseShares: List<ExpenseShareRequestDto>
)

data class ExpenseShareRequestDto(
    val userId: Long,
    val amount: Double
)