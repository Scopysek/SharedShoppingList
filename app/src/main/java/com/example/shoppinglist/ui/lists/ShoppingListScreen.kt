package com.example.shoppinglist.ui.lists

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.shoppinglist.ui.components.ShoppingItemRow


// Hlavní obrazovka: formular a seznam
@Composable
fun ShoppingListScreen(viewModel: ShoppingViewModel = viewModel()) {
    val items by viewModel.items.collectAsState()
    val error by viewModel.error.collectAsState()

    //(remember = prezije překreslení)
    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        // chyba
        error?.let { Text("Chyba: $it", color = MaterialTheme.colorScheme.error) }

        // Řádek formuláře: název, počet, tlačítko
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = name, onValueChange = { name = it },
                label = { Text("Položka" ) },
                modifier = Modifier.weight(2f), singleLine = true
            )
            Spacer(Modifier.width(8.dp))
            OutlinedTextField(
                value = quantity, onValueChange = { quantity = it },
                label = { Text("Počet") },
                modifier = Modifier.weight(1f), singleLine = true
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = {
                viewModel.addItem(name, quantity)
                name = ""; quantity = ""
            }) { Text("+") }
        }

        //posouvací seznam, vykresluje jen řádky, které jsou vidět
        LazyColumn(Modifier.fillMaxSize()) {
            items(items, key = { it.id }) { item ->
                ShoppingItemRow(
                    item = item,
                    onCheckedChange = { viewModel.toggle(item) }
                )
            }
        }
    }
}