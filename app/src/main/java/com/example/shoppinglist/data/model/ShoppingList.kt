package com.example.shoppinglist.data.model

import com.google.firebase.firestore.DocumentId
data class ShoppingList(

    @DocumentId
    val listID: String = "",
    val name: String = "",
    var ownerID : String = "",
    val members: List<String> = emptyList(),
    var createdAt: Long = System.currentTimeMillis()
)