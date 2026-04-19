package com.ferrinsa.fairpartner.mobile.data.remote.api

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expensegroup.ExpenseGroupResponseDto
import retrofit2.http.GET

interface ExpenseGroupApi {

    @GET("expense-groups/me/groups")
    suspend fun getMyGroups(): List<ExpenseGroupResponseDto>

}