package com.example.shoppinglist.ui.auth

import com.google.firebase.auth.FirebaseAuth


fun registerUser(
    email: String,
    password: String,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    val auth = FirebaseAuth.getInstance()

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

