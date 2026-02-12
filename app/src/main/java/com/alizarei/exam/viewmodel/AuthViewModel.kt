package com.alizarei.exam.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alizarei.exam.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repo: AuthRepository
) : ViewModel() {


    var authState by mutableStateOf<String?>(null)
        private set


    fun login(email: String) = viewModelScope.launch {
        authState = if (repo.login(email) != null) "SUCCESS" else "ERROR"
    }

    fun name(name1: String) = viewModelScope.launch {
        authState = if (repo.name(name1) != null) "SUCCESS" else "ERROR"

    }
    fun profile(name: String, phone: String, date: String, gender: Boolean) = viewModelScope.launch {
        authState = if (repo.profile(name, phone, date, gender) != null) "SUCCESS" else "ERROR"


    }



}