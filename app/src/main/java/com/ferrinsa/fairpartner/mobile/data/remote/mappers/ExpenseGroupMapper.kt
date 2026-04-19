package com.ferrinsa.fairpartner.mobile.data.remote.mappers

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expensegroup.ExpenseGroupResponseDto
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expensegroup.GroupUserDto
import com.ferrinsa.fairpartner.mobile.domain.model.ExpenseGroup
import com.ferrinsa.fairpartner.mobile.domain.model.GroupUser

fun ExpenseGroupResponseDto.toDomain(): ExpenseGroup {
    return ExpenseGroup(
        id = id,
        name = name,
        description = description,
        icon = icon,
        users = users.map { it.toDomain() }
    )
}

fun GroupUserDto.toDomain(): GroupUser {
    return GroupUser(
        id = id,
        name = name
    )
}