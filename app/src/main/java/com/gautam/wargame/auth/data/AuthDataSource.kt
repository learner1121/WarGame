package com.gautam.wargame.auth.data

import android.annotation.SuppressLint
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthDataSource @Inject constructor(
    private val firebaseAuth: FirebaseAuth
){
    @SuppressLint("SuspiciousIndentation")
    suspend fun signIn(email: String, password:String): FirebaseUser?{
        val result = firebaseAuth
            .signInWithEmailAndPassword(email,password)
            .await()
            return result.user
    }
    suspend fun signUp(email: String,password: String): FirebaseUser?{
        val result = firebaseAuth
            .createUserWithEmailAndPassword(email,password)
            .await()
        return result.user
    }

    fun signOut(){
        firebaseAuth.signOut()
    }
    suspend fun getToken(): String?{
        val user = firebaseAuth.currentUser ?: return null
        return user.getIdToken(true).await().token
    }
    fun currentUser(): FirebaseUser?{
        return firebaseAuth.currentUser
    }

}