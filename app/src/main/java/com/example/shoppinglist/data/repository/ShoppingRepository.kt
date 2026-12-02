package com.example.shoppinglist.data.repository

import com.example.shoppinglist.data.model.ShoppingItem
import kotlinx.coroutines.flow.Flow
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow


class ShoppingRepository(
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance() // instance databáze
) {

    private fun items(listId: String) =
        db.collection("lists").document(listId).collection("items")


    fun observeItems(listId: String): Flow<List<ShoppingItem>> = callbackFlow {
        val registration = items(listId)
            .orderBy("createdAt")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                trySend(snapshot?.toObjects(ShoppingItem::class.java) ?: emptyList())
            }
        awaitClose { registration.remove() }
    }


    fun addItem(listId: String, item: ShoppingItem) {
        items(listId).add(item)
    }

    fun setChecked(listId: String, itemId: String, checked: Boolean) {
        items(listId).document(itemId).update("checked", checked)
    }

    fun deleteItem(listId: String, itemId: String) {
        items(listId).document(itemId).delete()
    }
}