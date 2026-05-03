package com.ferrinsa.fairpartner.mobile.data.repository

import com.ferrinsa.fairpartner.mobile.data.remote.api.SettlementApi
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.settlement.NewSettlementRequestDto
import com.ferrinsa.fairpartner.mobile.data.remote.mappers.toDomain
import com.ferrinsa.fairpartner.mobile.domain.model.Settlement
import com.ferrinsa.fairpartner.mobile.domain.repository.SettlementRepository
import javax.inject.Inject

class SettlementRepositoryImpl @Inject constructor(private val api: SettlementApi) :
    SettlementRepository {

    override suspend fun getSettlementsByGroup(groupId: Long): List<Settlement> {
        return api.getSettlementsByGroup(groupId).map { it.toDomain() }
    }

    override suspend fun getSettlementById(settlementId: Long): Settlement {
        return api.getSettlementById(settlementId).toDomain()
    }

    override suspend fun createSettlement(
        expenseGroupId: Long,
        toUserId: Long,
        amount: Double
    ): Settlement {
        return api.createSettlement(
            NewSettlementRequestDto(
                expenseGroupId = expenseGroupId,
                toUserId = toUserId,
                amount = amount
            )
        ).toDomain()
    }

    override suspend fun deleteSettlement(settlementId: Long) {
        api.deleteSettlement(settlementId)
    }

}