package com.ferrinsa.fairpartner.mobile.domain.model

data class ExpenseGroup(
    val id: Long,
    val name: String,
    val description: String?,
    val icon: String?,
    val users: List<GroupUser>
)

data class GroupUser(
    val id: Long,
    val name: String
)