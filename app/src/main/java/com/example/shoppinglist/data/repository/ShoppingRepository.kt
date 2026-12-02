package com.example.shoppinglist.data.repository

import com.example.shoppinglist.data.model.ShoppingItem
import kotlinx.coroutines.flow.Flow
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow


// Repository = jediné místo, které mluví přímo s Firestore.
// ViewModel a UI o Firestore nic nevědí, jen volají tyhle funkce.
class ShoppingRepository(
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance() // instance databáze
) {
    // Pomocná funkce: vrátí cestu lists/{listId}/items,
    // tedy podkolekci s položkami jednoho konkrétního seznamu.
    private fun items(listId: String) =
        db.collection("lists").document(listId).collection("items")

    // Vrací Flow se seznamem položek. Pokaždé, když se data ve Firestore změní
    // (i od jiného uživatele), Flow pošle nový aktuální seznam.
    fun observeItems(listId: String): Flow<List<ShoppingItem>> = callbackFlow {
        // addSnapshotListener = Firestore nám sám volá tenhle blok při každé změně dat
        val registration = items(listId)
            .orderBy("createdAt") // řadí podle času vytvoření, nejstarší nahoře
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    // Něco se pokazilo (např. oprávnění), ukončí Flow s chybou
                    close(error)
                    return@addSnapshotListener
                }
                // Převede dokumenty z Firestore na objekty ShoppingItem a pošle je dál
                trySend(snapshot?.toObjects(ShoppingItem::class.java) ?: emptyList())
            }
        // Když už nikdo Flow neposlouchá, odpojí listener, ať nepřenáší data zbytečně
        awaitClose { registration.remove() }
    }

    // Přidá novou položku do seznamu. Firestore sám vygeneruje ID dokumentu.
    // Nečekáme na potvrzení ze serveru, zápis se uloží lokálně a listener ho ukáže hned.
    fun addItem(listId: String, item: ShoppingItem) {
        items(listId).add(item)
    }

    // Změní jen pole "checked" u jedné položky (odškrtnutí/zaškrtnutí)
    fun setChecked(listId: String, itemId: String, checked: Boolean) {
        items(listId).document(itemId).update("checked", checked)
    }

    // Smaže jednu položku podle jejího ID
    fun deleteItem(listId: String, itemId: String) {
        items(listId).document(itemId).delete()
    }
}