package com.gautam.wargame.userInterface

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gautam.wargame.auth.data.AuthRepository
import com.gautam.wargame.auth.domain.AuthResult
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository
): ViewModel(){

    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState

    fun login(email: String, password: String){
        _authState.value = AuthState(true)
        viewModelScope.launch {
            when(val result = authRepository.login(email,password)){
                is AuthResult.Success ->{
                    _authState.value = AuthState(isAuthenticated = true)
                }
                is AuthResult.Error -> {
                    _authState.value = AuthState(error = result.message)
                }

                AuthResult.Loading -> Unit
            }
        }
    }

    fun logout() {
        authRepository.logOut()
        _authState.value = AuthState()
    }
}

