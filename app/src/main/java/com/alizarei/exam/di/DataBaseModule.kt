package com.alizarei.exam.di

import android.content.Context
import androidx.room.Room
import com.alizarei.exam.data.local.Database
import com.alizarei.exam.data.local.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import kotlin.jvm.java

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {


    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): Database =
        Room.databaseBuilder(context, Database::class.java, "app_db").build()


    @Provides
    fun provideUserDao(db: Database): UserDao = db.userDao()
}