package com.ferrinsa.fairpartner.mobile.data.remote.api

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.balance.ExpensesAndBalanceResponseDto
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense.CreateExpenseRequestDto
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense.CreateExpenseResponseDto
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.expense.ExpenseDetailResponseDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ExpenseApi {

    @GET("expenses/me/expense-group/{groupId}")
    suspend fun getExpensesByGroup(@Path("groupId") groupId: Long): ExpensesAndBalanceResponseDto

    @POST("expenses/me")
    suspend fun createExpense(@Body request: CreateExpenseRequestDto): CreateExpenseResponseDto

    @GET("expenses/me/{expenseId}")
    suspend fun getExpenseById(@Path("expenseId") expenseId: Long): ExpenseDetailResponseDto

    @DELETE("expenses/me/{expenseId}")
    suspend fun deleteExpense(@Path("expenseId") expenseId: Long)

}