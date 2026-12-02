package com.example.shoppinglist.data.model

import com.google.firebase.firestore.DocumentId
data class ShoppingItem (

    @DocumentId
    val id: String = "",
    val name: String = "",
    val quantity: String = "",
    val category: String = "Other",

    var isChecked: Boolean = false,
    var addedBy: String = "",
    var createdAt: Long = System.currentTimeMillis()


)