package com.gautam.wargame.auth.data

import com.gautam.wargame.auth.domain.AuthResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val authDataSource: AuthDataSource
){
    suspend fun login(email: String,password: String): AuthResult =
        withContext(Dispatchers.IO){
            try {
                val user = authDataSource.signIn(email,password)
                if (user!=null){
                    AuthResult.Success(user.uid)
                }
                else{
                    AuthResult.Error("Login Failed")
                }
            }catch (e: Exception){
                AuthResult.Error(e.message?:"Unknown Error")
            }
        }
    suspend fun signUp(email: String,password: String) : AuthResult =
        withContext(Dispatchers.IO){
            try {
                val user = authDataSource.signUp(email,password)
                if (user!=null){
                    AuthResult.Success(user.uid)
                }
                else{
                    AuthResult.Error("SignUp Failed")
                }
            }catch (e: Exception){
                AuthResult.Error(e.message ?: "Unknown Error while SignUp")
            }
        }

    fun logOut(){
        authDataSource.signOut()
    }
    suspend fun getToken(): String?{
        return authDataSource.getToken()
    }
    fun isLoggedIn(): Boolean{
        return authDataSource.currentUser() != null
    }
}