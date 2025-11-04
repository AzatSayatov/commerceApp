package com.example.commerceapp.domain.auth

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commerceapp.data.auth.ApiClient
import com.example.commerceapp.data.auth.Login
import com.example.commerceapp.data.auth.SignUp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val _state = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val state = _state.asStateFlow()

    fun login(userName: String, password: String) {
        viewModelScope.launch {
            try {
                val response = ApiClient.authApi.login(Login(
                    username = userName,
                    password = password
                ))
                if (response.isSuccessful){
                    _state.value = LoginUiState.Success(response.body()?.token ?: "")
                }else{
                    _state.value = LoginUiState.Error(response.errorBody()?.string() ?: "Unknown error")
                }
            } catch (e: Exception) {
                _state.value = LoginUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
    fun signUp(userName: String, password: String,mail: String,context: Context){
        viewModelScope.launch {
            try {
                val response = ApiClient.authApi.signUp(
                    SignUp(
                        username = userName,
                        password = password,
                        email = mail
                    )
                )
                if (response.isSuccessful){
                    Toast.makeText(context, "Success", Toast.LENGTH_SHORT).show()
                }else{
                    Toast.makeText(context, "Error", Toast.LENGTH_SHORT).show()
                }
            }catch (e: Exception){
                Toast.makeText(context, "Error", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
sealed class LoginUiState {
    object Idle : LoginUiState()
    object Loading : LoginUiState()
    data class Success(val token: String) : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}