package com.ferrinsa.fairpartner.mobile.domain.repository

import com.ferrinsa.fairpartner.mobile.domain.model.Settlement

interface SettlementRepository {

    suspend fun getSettlementsByGroup(groupId: Long): List<Settlement>

    suspend fun getSettlementById(settlementId: Long): Settlement

    suspend fun createSettlement(
        expenseGroupId: Long,
        toUserId: Long,
        amount: Double
    ): Settlement

    suspend fun deleteSettlement(settlementId: Long)

}