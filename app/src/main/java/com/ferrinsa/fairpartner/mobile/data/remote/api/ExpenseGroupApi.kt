package com.ferrinsa.fairpartner.mobile.data.remote.api

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expensegroup.CreateGroupRequestDto
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expensegroup.ExpenseGroupResponseDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ExpenseGroupApi {

    @GET("expense-groups/me/groups")
    suspend fun getMyGroups(): List<ExpenseGroupResponseDto>

    @GET("expense-groups/me/groups/{groupId}")
    suspend fun getGroupById(@Path("groupId") groupId: Long): ExpenseGroupResponseDto

    @POST("expense-groups/me/groups")
    suspend fun createGroup(@Body request: CreateGroupRequestDto)

    @DELETE("expense-groups/me/groups/{groupId}")
    suspend fun deleteExpenseGroup(@Path("groupId") groupId: Long)

}