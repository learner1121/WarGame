package com.gautam.wargame.mission.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gautam.wargame.auth.data.AuthRepository
import com.gautam.wargame.auth.domain.AuthResult
import com.gautam.wargame.util.AuthState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignupViewModel @Inject constructor(
    private val authRepository: AuthRepository
): ViewModel(){

    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState

    fun signup(email: String, password: String){
        _authState.value = AuthState(true)

        viewModelScope.launch {
            when(val result = authRepository.signUp(email,password)){
                    is AuthResult.Success -> {_authState.value = AuthState(isAuthenticated = true)
                    }
                is AuthResult.Error -> {_authState.value = AuthState(error = result.message)
                }

                AuthResult.Loading -> Unit
            }
        }
    }
}