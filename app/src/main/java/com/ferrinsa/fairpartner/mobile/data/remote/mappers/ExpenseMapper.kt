package com.ferrinsa.fairpartner.mobile.data.remote.mappers

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense.CreateExpenseResponseDto
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense.ExpenseDetailResponseDto
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense.ExpenseShareResponseDto
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense.ExpenseSummaryResponseDTO
import com.ferrinsa.fairpartner.mobile.domain.model.Expense
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseDetail
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseShareDetail

fun ExpenseSummaryResponseDTO.toDomain(): Expense {
    return Expense(
        id = id,
        name = name,
        description = description,
        icon = icon,
        createdDate = createdDate,
        amount = amount
    )
}

fun CreateExpenseResponseDto.toDomain(): Expense {
    return Expense(
        id = id,
        name = name,
        description = description,
        icon = icon,
        createdDate = createdDate,
        amount = amount
    )
}

fun ExpenseDetailResponseDto.toDomain(): ExpenseDetail {
    return ExpenseDetail(
        id = id,
        name = name,
        description = description,
        icon = icon,
        createdDate = createdDate,
        amount = amount,
        payerId = payerId,
        expenseShares = expenseShares.map { it.toDomain() }
    )
}

fun ExpenseShareResponseDto.toDomain(): ExpenseShareDetail {
    return ExpenseShareDetail(
        userId = userId,
        email = email,
        amount = amount
    )
}