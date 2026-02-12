package com.alizarei.exam.repository

import android.util.Log
import com.google.gson.JsonSyntaxException
import jakarta.inject.Inject
import jakarta.inject.Singleton
import java.io.IOException
import java.net.SocketTimeoutException


@Singleton
class ApiRepository @Inject constructor() {

    suspend fun <T> safeGetData(request: suspend () -> T): Result<T>{

        return try {
            val response = request()
            Result.success(response)
        } catch (e: Exception) {
            when(e) {
                is SocketTimeoutException -> Log.i("TAG", "Timeout")
                is IOException -> Log.i("TAG", "IO")
                is NullPointerException -> Log.i("TAG", "Null")
                is JsonSyntaxException -> Log.i("TAG", "Json")
                else -> Log.i("TAG", "unknownError${e.message}")
            }
            Result.failure(e)


        }
    }


}
