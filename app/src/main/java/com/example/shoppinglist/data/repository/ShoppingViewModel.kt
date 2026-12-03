package com.example.shoppinglist.data.repository

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppinglist.data.model.ShoppingItem
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.stateIn


class ShoppingViewModel(
    private val repo: ShoppingRepository = ShoppingRepository()
) : ViewModel() {

    private val listId = "shared-list"

    private val currentUser: String get() =
        FirebaseAuth.getInstance().currentUser?.email ?: "neznámý"

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    val items: StateFlow<List<ShoppingItem>> = repo.observeItems(listId)
        .catch { e ->
            Log.e("Shopping", "Chyba listeneru", e)
            _error.value = e.message
            emit(emptyList())
        }

        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun addItem(name: String, quantity: Int) {
        if (name.isBlank() || quantity <= 0) return
        repo.addItem(
            listId,
            ShoppingItem(
                name = name.trim(),
                quantity = quantity,
                addedBy = currentUser
            )
        )
    }

    fun toggle(item: ShoppingItem) = repo.setChecked(listId, item.id, !item.checked)
    fun delete(item: ShoppingItem) = repo.deleteItem(listId, item.id)
}