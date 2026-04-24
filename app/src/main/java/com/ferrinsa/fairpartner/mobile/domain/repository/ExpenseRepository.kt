package com.ferrinsa.fairpartner.mobile.domain.repository

import com.ferrinsa.fairpartner.mobile.domain.model.ExpensesAndBalance

interface ExpenseRepository {

    suspend fun getExpensesByGroup(groupId: Long): ExpensesAndBalance

}