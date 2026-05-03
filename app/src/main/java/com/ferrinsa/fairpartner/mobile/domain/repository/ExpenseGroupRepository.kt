package com.ferrinsa.fairpartner.mobile.domain.repository

import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseGroup

interface ExpenseGroupRepository {

    suspend fun getMyGroups(): List<ExpenseGroup>

    suspend fun getGroupById(groupId: Long): ExpenseGroup

    suspend fun createGroup(
        name: String,
        description: String,
        icon: String
    )

    suspend fun deleteExpenseGroup(groupId: Long)

}