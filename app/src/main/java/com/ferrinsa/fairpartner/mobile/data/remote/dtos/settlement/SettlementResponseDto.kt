package com.ferrinsa.fairpartner.mobile.data.remote.dtos.settlement

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expensegroup.GroupUserDto

data class SettlementResponseDto(
    val id: Long,
    val expenseGroupId: Long,
    val fromUserId: GroupUserDto,
    val toUserId: GroupUserDto,
    val amount: Double,
    val createDate: String
)