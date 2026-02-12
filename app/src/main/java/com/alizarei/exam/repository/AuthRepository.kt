package com.alizarei.exam.repository

import com.alizarei.exam.data.local.UserDao
import com.alizarei.exam.entity.UserEntity
import jakarta.inject.Inject

class AuthRepository @Inject constructor(
    private val dao: UserDao
) {

    suspend fun login(email: String) =
        dao.login(email)

    suspend fun name(name1: String) =
        dao.name(name1)

    suspend fun profile(name: String, phone: String, date: String, gender: Boolean) =
        dao.profile(name, phone, date, gender)

    suspend fun update(user: UserEntity) =
        dao.update(user)

}