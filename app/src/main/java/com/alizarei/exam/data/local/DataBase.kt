package com.alizarei.exam.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.alizarei.exam.entity.UserEntity

@Database(entities = [UserEntity::class], version = 1)
abstract class Database : RoomDatabase() {
    abstract fun userDao(): UserDao
}