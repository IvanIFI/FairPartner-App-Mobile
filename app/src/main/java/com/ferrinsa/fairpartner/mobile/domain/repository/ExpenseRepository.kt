package com.ferrinsa.fairpartner.mobile.domain.repository

import com.ferrinsa.fairpartner.mobile.domain.model.Expense
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseDetail
import com.ferrinsa.fairpartner.mobile.domain.model.ExpensesAndBalance

interface ExpenseRepository {

    suspend fun getExpensesByGroup(groupId: Long): ExpensesAndBalance

    suspend fun createExpense(
        expenseGroupId: Long,
        categoryId: Long,
        name: String,
        description: String?,
        icon: String?,
        amount: Double,
        payerUserId: Long,
        shares: List<Pair<Long, Double>>
    ): Expense

    suspend fun getExpenseById(expenseId: Long): ExpenseDetail

    suspend fun deleteExpense(expenseId: Long)

}