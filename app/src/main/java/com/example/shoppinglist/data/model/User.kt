package com.example.shoppinglist.data.model

import com.google.firebase.firestore.DocumentId

data class User (

    @DocumentId
    val userID: String = "",
    var displayname: String = ""
)