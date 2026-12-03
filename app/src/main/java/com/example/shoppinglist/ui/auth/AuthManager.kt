package com.example.shoppinglist.ui.auth

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException


fun registerUser(
    email: String,
    password: String,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    val auth = FirebaseAuth.getInstance()

    if (email.isBlank() || password.isBlank()) {
        onError("Please enter your email and password")
        return
    }

    if (password.length < 6) {
        onError("Password must be at least 6 characters")
        return
    }
    auth.createUserWithEmailAndPassword(
        email.trim(),
        password
    ).addOnCompleteListener { task ->
        if (task.isSuccessful) {
            onSuccess()
        } else {
            val message = when (task.exception) {
                is FirebaseAuthUserCollisionException -> "This e-mail is already used"
                is FirebaseAuthWeakPasswordException -> "Password is weak"
                is FirebaseAuthInvalidCredentialsException -> "E-mail has wrong format"
                is FirebaseNetworkException -> "No internet connection"
                else -> task.exception?.message ?: "Registration failed"
            }
            onError(message)
        }
    }
}

fun loginUser(
    email: String,
    password: String,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
){
    if (email.isBlank() || password.isBlank()) {
        onError("Please enter your email and password")
        return
    }
    FirebaseAuth.getInstance()
        .signInWithEmailAndPassword(email.trim(), password)
        .addOnCompleteListener { task ->
            if (task.isSuccessful) {
                onSuccess()
            } else {
                val message = when (task.exception) {
                    is FirebaseAuthInvalidCredentialsException,
                    is FirebaseAuthInvalidUserException -> "Incorrect e-mail or password"
                    is FirebaseNetworkException -> "No internet connection"
                    else -> task.exception?.message ?: "Login failed"
                }
                onError(message)
            }
        }
}

