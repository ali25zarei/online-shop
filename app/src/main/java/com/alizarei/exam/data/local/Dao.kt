package com.alizarei.exam.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.alizarei.exam.entity.UserEntity

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: UserEntity)


    @Query("SELECT * FROM users WHERE email = :email")
    suspend fun login(email: String): UserEntity?


    @Query("SELECT * FROM users WHERE name = :name1")
    suspend fun name(name1: String): UserEntity?


    @Query("SELECT * FROM users WHERE name = :name And phone = :phone And date = :date And gender = :gender")
    suspend fun profile(name: String, phone: String, date: String, gender: Boolean): UserEntity?


    @Update
    suspend fun update(user: UserEntity)
}