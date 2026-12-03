
package com.example.shoppinglist.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.shoppinglist.data.repository.ShoppingViewModel
import com.example.shoppinglist.ui.components.ShoppingItemRow
import com.google.firebase.auth.FirebaseAuth

@Composable
fun ShoppingListScreen(
    viewModel: ShoppingViewModel = viewModel(),
    onLogout: () -> Unit
) {
    val items by viewModel.items.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()

    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }

    val userEmail = FirebaseAuth.getInstance().currentUser?.email ?: "Neznámý uživatel"
    var menuOpen by remember { mutableStateOf(false) }
    val doneCount = items.count { it.checked }

    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("Nákupní seznam  $doneCount / ${items.size}") },
                actions = {
                    Box {
                        IconButton(onClick = { menuOpen = true }) {
                            Icon(Icons.Default.AccountCircle, contentDescription = "Profil")
                        }

                        DropdownMenu(
                            expanded = menuOpen,
                            onDismissRequest = { menuOpen = false }
                        ) {
                            Text(
                                "Přihlášen jako",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.outline,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                            Text(
                                userEmail,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                            )

                            HorizontalDivider(Modifier.padding(vertical = 4.dp))

                            DropdownMenuItem(
                                text = { Text("Odhlásit") },
                                leadingIcon = {
                                    Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null)
                                },
                                onClick = {
                                    menuOpen = false
                                    onLogout()
                                }
                            )
                        }
                    }
                }
            )
        },
        bottomBar = {
            Surface(
                tonalElevation = 3.dp,
                modifier = Modifier.imePadding()
            ) {
                Row(
                    modifier = Modifier
                        .navigationBarsPadding()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = name, onValueChange = { name = it },
                        label = { Text("Položka") },
                        modifier = Modifier.weight(2f), singleLine = true
                    )
                    Spacer(Modifier.width(8.dp))
                    OutlinedTextField(
                        value = quantity,
                        onValueChange = { new ->
                            if (new.length <= 3 && new.all { it.isDigit() }) quantity = new
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        label = { Text("Počet") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    Spacer(Modifier.width(8.dp))
                    FilledIconButton(onClick = {
                        val count = quantity.toIntOrNull() ?: 0
                        if (name.isNotBlank() && count > 0) {
                            viewModel.addItem(name, count)
                            name = ""; quantity = ""
                        }
                    }) { Icon(Icons.Default.Add, contentDescription = "Přidat") }
                }
            }
        }
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            error?.let {
                Text("Chyba: $it", color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(16.dp))
            }

            if (items.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Seznam je prázdný.\nPřidej první položku dole.",
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.outline)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(items, key = { it.id }, contentType = { "shopping_item" }) { item ->
                        Box(Modifier.animateItem()) {
                            ShoppingItemRow(
                                item = item,
                                onCheckedChange = { viewModel.toggle(item) },
                                onDelete = { viewModel.delete(item) }
                            )
                        }

                    }
                }
            }
        }
    }
}