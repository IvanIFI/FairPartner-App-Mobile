package com.ferrinsa.fairpartner.mobile.di

import com.ferrinsa.fairpartner.mobile.data.remote.api.AuthApi
import com.ferrinsa.fairpartner.mobile.data.remote.api.ExpenseApi
import com.ferrinsa.fairpartner.mobile.data.remote.api.ExpenseGroupApi
import com.ferrinsa.fairpartner.mobile.data.remote.api.SettlementApi
import com.ferrinsa.fairpartner.mobile.data.repository.AuthRepositoryImpl
import com.ferrinsa.fairpartner.mobile.data.repository.ExpenseGroupRepositoryImpl
import com.ferrinsa.fairpartner.mobile.data.repository.ExpenseRepositoryImpl
import com.ferrinsa.fairpartner.mobile.data.repository.SettlementRepositoryImpl
import com.ferrinsa.fairpartner.mobile.domain.repository.AuthRepository
import com.ferrinsa.fairpartner.mobile.domain.repository.ExpenseGroupRepository
import com.ferrinsa.fairpartner.mobile.domain.repository.ExpenseRepository
import com.ferrinsa.fairpartner.mobile.domain.repository.SettlementRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideAuthRepository(authApi: AuthApi): AuthRepository {
        return AuthRepositoryImpl(authApi)
    }

    @Provides
    @Singleton
    fun provideExpenseGroupRepository(api: ExpenseGroupApi): ExpenseGroupRepository {
        return ExpenseGroupRepositoryImpl(api)
    }


    @Provides
    fun provideExpenseRepository(api: ExpenseApi): ExpenseRepository {
        return ExpenseRepositoryImpl(api)
    }

    @Provides
    @Singleton
    fun provideSettlementRepository(api: SettlementApi): SettlementRepository {
        return SettlementRepositoryImpl(api)
    }


}