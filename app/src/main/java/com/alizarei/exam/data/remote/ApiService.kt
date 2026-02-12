package com.alizarei.exam.data.remote

import com.alizarei.exam.model.Product
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("wp/v2/product")
    suspend fun getProduct() : List<Product>
}

