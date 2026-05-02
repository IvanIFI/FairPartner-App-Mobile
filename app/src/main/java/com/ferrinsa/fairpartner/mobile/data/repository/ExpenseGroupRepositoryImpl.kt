package com.ferrinsa.fairpartner.mobile.data.repository

import com.ferrinsa.fairpartner.mobile.data.remote.api.ExpenseGroupApi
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

}