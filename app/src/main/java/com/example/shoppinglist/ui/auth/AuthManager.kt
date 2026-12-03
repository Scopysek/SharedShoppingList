package com.example.shoppinglist.ui.auth

import com.google.firebase.auth.FirebaseAuth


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
        }
        else {
            onError(
                task.exception?.message ?: "Registration failed"
            )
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
        onError("Vyplň e-mail a heslo")
        return
    }
    FirebaseAuth.getInstance()
        .signInWithEmailAndPassword(email.trim(), password)
        .addOnCompleteListener { task ->
            if (task.isSuccessful) onSuccess()
            else onError(task.exception?.message ?: "Přihlášení se nezdařilo")
        }
}

