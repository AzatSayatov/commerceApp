package com.example.commerceapp.domain.product

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commerceapp.data.auth.ApiClient
import com.example.commerceapp.data.products.Product
import com.example.commerceapp.domain.auth.LoginUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel: ViewModel() {
    private val _state = MutableStateFlow<UiState>(UiState.Idle)
    val state = _state.asStateFlow()

    fun offState(){
     _state.value = UiState.Idle
    }

    fun products(){
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                val response = ApiClient.authApi.products()
                if (response.isSuccessful){
                    _state.value = UiState.Success(
                        response.body() ?: emptyList()
                    )
//                    response.body()?.forEach {
//                        Log.d("MyLog", "products: ${it.title}")
//                    }
                }else{
                    _state.value = UiState.Error(response.errorBody()?.string() ?: "")
                    Log.d("MyLog", "products: ${response.errorBody()?.string()}")
                }
            }catch (e: Exception){
                _state.value = UiState.Error(e.localizedMessage)
                Log.d("MyLog", "products catch: ${e.localizedMessage}")
            }
        }
    }
}
sealed class UiState {
    object Idle : UiState()
    object Loading : UiState()
    data class Success(val products: List<Product>) : UiState()
    data class Error(val message: String) : UiState()
}