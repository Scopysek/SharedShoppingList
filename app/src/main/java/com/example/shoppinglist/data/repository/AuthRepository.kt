package com.example.shoppinglist.data.repository

import com.example.shoppinglist.data.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AuthRepository (
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
){
    suspend fun ensureSignedIn(): String {
        auth.currentUser?.let { return it.uid }

        val uid = auth.signInAnonymously().await().user!!.uid
        db.collection("users").document(uid)
            .set(User(userID = uid, displayName = "Host"))
            .await()
        return uid
    }
}