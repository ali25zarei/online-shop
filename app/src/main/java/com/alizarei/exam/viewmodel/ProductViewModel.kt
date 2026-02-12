package com.alizarei.exam.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alizarei.exam.model.ProductUiModel
import com.alizarei.exam.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch



@HiltViewModel
class ProductViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    init {
        fetchProducts()
    }

    fun fetchProducts() {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val list = repository.fetchProducts()
                _uiState.value = UiState.Success(list)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.localizedMessage ?: "خطای شبکه")
            }
        }
    }


}

sealed class UiState {
    object Loading : UiState()
    data class Success(val items: List<ProductUiModel>) : UiState()
    data class Error(val message: String) : UiState()
}

