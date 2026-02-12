package com.alizarei.exam.di

import com.alizarei.exam.data.remote.ApiService
import com.alizarei.exam.model.Product
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DaggerApiHandler {

    @Provides
    fun provideBaseUrl () = "https://birjand-shopping.ir/wp-json/"

    @Provides
    @Singleton
    fun provideRetrofit(baseUrl : String): Retrofit =
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService =
        retrofit.create(ApiService::class.java)





}



