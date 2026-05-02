package com.ferrinsa.fairpartner.mobile.domain.repository

import com.ferrinsa.fairpartner.mobile.domain.model.Settlement

interface SettlementRepository {

    suspend fun getSettlementsByGroup(groupId: Long): List<Settlement>

    suspend fun getSettlementById(settlementId: Long): Settlement

}