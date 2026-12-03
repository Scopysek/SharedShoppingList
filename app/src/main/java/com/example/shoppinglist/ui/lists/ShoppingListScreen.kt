
package com.example.shoppinglist.ui.lists

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.shoppinglist.ui.components.ShoppingItemRow

@Composable
fun ShoppingListScreen(
    viewModel: ShoppingViewModel = viewModel(),
    onLogout: () -> Unit
) {
    val items by viewModel.items.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()

    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .padding(16.dp)
            .padding(top = 48.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Shopping list")
            TextButton(onClick = onLogout) { Text("Odhlásit") }
        }
        error?.let {
            Text(
                text = "Chyba: $it",
                color = MaterialTheme.colorScheme.error
            )
        }



        Spacer(Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = items,
                key = { it.id },
                contentType = { "shopping_item" }
            ) { item ->
                ShoppingItemRow(
                    item = item,
                    onCheckedChange = { checked ->
                        viewModel.toggle(item)
                    },
                    onDelete = {viewModel.delete(item)}
                )
            }
        }
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Položka") },
                modifier = Modifier.weight(2f),
                singleLine = true
            )

            Spacer(Modifier.width(8.dp))

            OutlinedTextField(
                value = quantity,
                onValueChange = { quantity = it },
                label = { Text("Počet") },
                modifier = Modifier.weight(1f),
                singleLine = true
            )

            Spacer(Modifier.width(8.dp))

            Button(
                onClick = {
                    if (name.isNotBlank() && quantity.isNotBlank()) {
                        viewModel.addItem(name, quantity)
                        name = ""
                        quantity = ""
                    }
                }
            ) {
                Text("+")
            }
        }
    }
}
