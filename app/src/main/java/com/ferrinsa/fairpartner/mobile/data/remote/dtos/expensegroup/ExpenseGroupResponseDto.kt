package com.ferrinsa.fairpartner.mobile.data.remote.dtos.expensegroup

data class ExpenseGroupResponseDto(
    val id: Long,
    val name: String,
    val description: String?,
    val icon: String?,
    val users: List<GroupUserDto>
)

data class GroupUserDto(
    val id: Long,
    val name: String
)
