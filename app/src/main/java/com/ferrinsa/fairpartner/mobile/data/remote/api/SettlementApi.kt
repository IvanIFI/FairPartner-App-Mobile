package com.ferrinsa.fairpartner.mobile.data.remote.api

import com.ferrinsa.fairpartner.mobile.data.remote.dtos.settlement.NewSettlementRequestDto
import com.ferrinsa.fairpartner.mobile.data.remote.dtos.settlement.SettlementResponseDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface SettlementApi {

    @GET("settlements/me/group/{groupId}")
    suspend fun getSettlementsByGroup(@Path("groupId") groupId: Long): List<SettlementResponseDto>

    @GET("settlements/me/{settlementId}")
    suspend fun getSettlementById(@Path("settlementId") settlementId: Long): SettlementResponseDto

    @POST("settlements/me")
    suspend fun createSettlement(@Body request: NewSettlementRequestDto): SettlementResponseDto

    @DELETE("settlements/me/{settlementId}")
    suspend fun deleteSettlement(@Path("settlementId") settlementId: Long)

}