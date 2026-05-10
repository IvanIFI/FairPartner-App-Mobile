package com.ferrinsa.fairpartner.mobile.data.repository

import com.ferrinsa.fairpartner.mobile.data.remote.api.ExpenseApi
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense.CreateExpenseRequestDto
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense.ExpenseShareRequestDto
import com.ferrinsa.fairpartner.mobile.data.remote.mappers.toDomain
import com.ferrinsa.fairpartner.mobile.domain.model.Expense
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseDetail
import com.ferrinsa.fairpartner.mobile.domain.model.ExpensesAndBalance
import com.ferrinsa.fairpartner.mobile.domain.repository.ExpenseRepository
import javax.inject.Inject

class ExpenseRepositoryImpl @Inject constructor(private val api: ExpenseApi) : ExpenseRepository {

    override suspend fun getExpensesByGroup(groupId: Long): ExpensesAndBalance {
        return api.getExpensesByGroup(groupId).toDomain()
    }

    override suspend fun createExpense(
        expenseGroupId: Long,
        categoryId: Long,
        name: String,
        description: String?,
        icon: String?,
        amount: Double,
        payerUserId: Long,
        shares: List<Pair<Long, Double>>
    ): Expense {
        val createExpenseRequestDto = CreateExpenseRequestDto(
            expenseGroupId = expenseGroupId,
            categoryId = categoryId,
            name = name,
            description = description,
            icon = icon,
            amount = amount,
            payerUserId = payerUserId,
            expenseShares = shares.map { share ->
                ExpenseShareRequestDto(
                    userId = share.first,
                    amount = share.second
                )
            }
        )

        val createExpenseResponseDto = api.createExpense(createExpenseRequestDto)
        return createExpenseResponseDto.toDomain()
    }

    override suspend fun getExpenseById(expenseId: Long): ExpenseDetail {
        return api.getExpenseById(expenseId).toDomain()
    }

    override suspend fun deleteExpense(expenseId: Long) {
        api.deleteExpense(expenseId)
    }

}