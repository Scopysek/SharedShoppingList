package com.example.shoppinglist.data.model

import com.google.firebase.firestore.DocumentId
data class ShoppingItem (

    @DocumentId
    val id: String = "",
    val name: String = "",
    val quantity: String = "",
    val category: String = "Other",

    val checked: Boolean = false,
    val addedBy: String = "",
    val createdAt: Long = System.currentTimeMillis()


)