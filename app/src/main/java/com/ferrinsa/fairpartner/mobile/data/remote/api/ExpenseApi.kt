package com.ferrinsa.fairpartner.mobile.data.remote.api

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.balance.ExpensesAndBalanceResponseDto
import retrofit2.http.GET
import retrofit2.http.Path

interface ExpenseApi {

    @GET("expenses/me/expense-group/{groupId}")
    suspend fun getExpensesByGroup(@Path("groupId") groupId: Long): ExpensesAndBalanceResponseDto
    
}