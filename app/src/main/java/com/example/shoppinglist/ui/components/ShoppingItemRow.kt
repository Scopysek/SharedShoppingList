
package com.example.shoppinglist.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.data.model.ShoppingItem

@Composable
fun ShoppingItemRow(
    item: ShoppingItem,
    onCheckedChange: (Boolean) -> Unit,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = item.checked, onCheckedChange = onCheckedChange)

        // Název s počtem a pod ním malým písmem, kdo položku přidal
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "${item.name} (${item.quantity})",
                // Odškrtnutá položka je přeškrtnutá
                textDecoration = if (item.checked) TextDecoration.LineThrough else null
            )
            if (item.addedBy.isNotBlank()) {
                Text(
                    text = item.addedBy,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.outline
                )
            }
        }

        // Ikona koše smaže položku ze sdíleného seznamu
        IconButton(onClick = onDelete) {
            Icon(Icons.Default.Delete, contentDescription = "Smazat")
        }
    }
}
