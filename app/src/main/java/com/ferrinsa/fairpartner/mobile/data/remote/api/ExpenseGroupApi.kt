package com.ferrinsa.fairpartner.mobile.data.remote.api

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expensegroup.ExpenseGroupResponseDto
import retrofit2.http.GET
import retrofit2.http.Path

interface ExpenseGroupApi {

    @GET("expense-groups/me/groups")
    suspend fun getMyGroups(): List<ExpenseGroupResponseDto>

    @GET("expense-groups/me/groups/{groupId}")
    suspend fun getGroupById(@Path("groupId") groupId: Long): ExpenseGroupResponseDto

}