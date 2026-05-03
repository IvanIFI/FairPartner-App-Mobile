package com.ferrinsa.fairpartner.mobile.data.repository

import com.ferrinsa.fairpartner.mobile.data.remote.api.ExpenseGroupApi
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expensegroup.CreateGroupRequestDto
import com.ferrinsa.fairpartner.mobile.data.remote.mappers.toDomain
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseGroup
import com.ferrinsa.fairpartner.mobile.domain.repository.ExpenseGroupRepository
import javax.inject.Inject

class ExpenseGroupRepositoryImpl @Inject constructor(private val api: ExpenseGroupApi) :
    ExpenseGroupRepository {

    override suspend fun getMyGroups(): List<ExpenseGroup> {
        return api.getMyGroups().map { it.toDomain() }
    }

    override suspend fun getGroupById(groupId: Long): ExpenseGroup {
        return api.getGroupById(groupId).toDomain()
    }

    override suspend fun createGroup(
        name: String,
        description: String,
        icon: String
    ) {
        api.createGroup(
            CreateGroupRequestDto(name, description, icon)
        )
    }

    override suspend fun deleteExpenseGroup(groupId: Long) {
        api.deleteExpenseGroup(groupId)
    }

}