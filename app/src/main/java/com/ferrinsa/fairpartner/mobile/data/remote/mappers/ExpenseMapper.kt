package com.ferrinsa.fairpartner.mobile.data.remote.mappers

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense.CreateExpenseResponseDto
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense.ExpenseSummaryResponseDTO
import com.ferrinsa.fairpartner.mobile.domain.model.Expense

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