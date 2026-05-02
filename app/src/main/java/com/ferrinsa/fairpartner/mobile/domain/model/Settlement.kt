package com.ferrinsa.fairpartner.mobile.domain.model

data class Settlement(
    val id: Long,
    val expenseGroupId: Long,
    val fromUser: GroupUser,
    val toUser: GroupUser,
    val amount: Double,
    val createdDate: String
)