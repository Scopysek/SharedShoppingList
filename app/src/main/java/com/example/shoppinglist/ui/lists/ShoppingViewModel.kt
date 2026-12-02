package com.example.shoppinglist.ui.lists

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppinglist.data.model.ShoppingItem
import com.example.shoppinglist.data.repository.ShoppingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.stateIn


// ViewModel drží stav obrazovky a přežije otočení telefonu.
class ShoppingViewModel(
    private val repo: ShoppingRepository = ShoppingRepository()
) : ViewModel() {

    private val listId = "demo-list"
    private val currentUserId = "local-user"


    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    val items: StateFlow<List<ShoppingItem>> = repo.observeItems(listId)
        .catch { e ->
            Log.e("Shopping", "Chyba listeneru", e)
            _error.value = e.message
            emit(emptyList())
        }

        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun addItem(name: String, quantity: String) {
        if (name.isBlank()) return
        repo.addItem(
            listId,
            ShoppingItem(name = name.trim(), quantity = quantity.trim(), addedBy = currentUserId)
        )
    }

    // Přepne stav položky: odškrtnutá se zaškrtne a naopak
    fun toggle(item: ShoppingItem) = repo.setChecked(listId, item.id, !item.checked)

    // Smaže položku
    fun delete(item: ShoppingItem) = repo.deleteItem(listId, item.id)
}