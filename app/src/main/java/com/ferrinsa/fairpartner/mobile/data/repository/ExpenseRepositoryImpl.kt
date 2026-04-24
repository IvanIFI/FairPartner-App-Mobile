package com.ferrinsa.fairpartner.mobile.data.repository

import com.ferrinsa.fairpartner.mobile.data.remote.api.ExpenseApi
import com.ferrinsa.fairpartner.mobile.data.remote.mappers.toDomain
import com.ferrinsa.fairpartner.mobile.domain.model.ExpensesAndBalance
import com.ferrinsa.fairpartner.mobile.domain.repository.ExpenseRepository
import javax.inject.Inject

class ExpenseRepositoryImpl @Inject constructor(private val api: ExpenseApi) : ExpenseRepository {

    override suspend fun getExpensesByGroup(groupId: Long): ExpensesAndBalance {
        return api.getExpensesByGroup(groupId).toDomain()
    }

}