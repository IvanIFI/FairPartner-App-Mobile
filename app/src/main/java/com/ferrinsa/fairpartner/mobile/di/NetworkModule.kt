package com.ferrinsa.fairpartner.mobile.di

import com.ferrinsa.fairpartner.mobile.BuildConfig
import com.ferrinsa.fairpartner.mobile.core.constants.ApiConstants
import com.ferrinsa.fairpartner.mobile.data.remote.api.AuthApi
import com.ferrinsa.fairpartner.mobile.data.remote.api.ExpenseApi
import com.ferrinsa.fairpartner.mobile.data.remote.api.ExpenseGroupApi
import com.ferrinsa.fairpartner.mobile.data.remote.api.SettlementApi
import com.ferrinsa.fairpartner.mobile.data.remote.interceptor.AuthInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import timber.log.Timber
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(ApiConstants.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor { message ->
            Timber.tag("API").d(message)
        }.apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BODY
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor,
        authInterceptor: AuthInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(loggingInterceptor)
            .build()
    }

    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi {
        return retrofit.create(AuthApi::class.java)
    }

    @Provides
    @Singleton
    fun provideExpenseGroupApi(retrofit: Retrofit): ExpenseGroupApi {
        return retrofit.create(ExpenseGroupApi::class.java)
    }

    @Provides
    @Singleton
    fun provideExpenseApi(retrofit: Retrofit): ExpenseApi {
        return retrofit.create(ExpenseApi::class.java)
    }

    @Provides
    @Singleton
    fun provideSettlementApi(retrofit: Retrofit): SettlementApi {
        return retrofit.create(SettlementApi::class.java)
    }


}
