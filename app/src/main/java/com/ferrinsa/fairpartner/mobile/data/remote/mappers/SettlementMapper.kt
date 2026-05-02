package com.ferrinsa.fairpartner.mobile.data.remote.mappers

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.settlement.SettlementResponseDto
import com.ferrinsa.fairpartner.mobile.domain.model.GroupUser
import com.ferrinsa.fairpartner.mobile.domain.model.Settlement

fun SettlementResponseDto.toDomain(): Settlement {
    return Settlement(
        id = id,
        expenseGroupId = expenseGroupId,
        fromUser = GroupUser(
            id = fromUserId.id,
            name = fromUserId.name
        ),
        toUser = GroupUser(
            id = toUserId.id,
            name = toUserId.name
        ),
        amount = amount,
        createdDate = createDate
    )
}