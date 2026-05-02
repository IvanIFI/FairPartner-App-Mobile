package com.ferrinsa.fairpartner.mobile.data.remote.dtos.expensegroup

data class CreateGroupRequestDto(
    val name: String,
    val description: String,
    val icon: String
)