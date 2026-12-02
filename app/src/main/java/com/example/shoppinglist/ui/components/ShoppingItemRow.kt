package com.example.shoppinglist.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.data.model.ShoppingItem

@Composable
fun ShoppingItemRow(item: ShoppingItem, onCheckedChange: (Boolean) -> Unit,
                    modifier: Modifier = Modifier) {
    Row(modifier = modifier.fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically) {

        Text(
            text = if (item.quantity.isNotBlank()) "${item.name} (${item.quantity})" else item.name,
            modifier = Modifier.weight(1f),
            textDecoration = if (item.checked) TextDecoration.LineThrough else null,
            color = if (item.checked) MaterialTheme.colorScheme.outline
            else MaterialTheme.colorScheme.onSurface
        )
        Checkbox(
            checked = item.checked,
            onCheckedChange = onCheckedChange
        )
    }
}
@Preview(showBackground = true)
@Composable
private fun ShoppingItemRowPreview() {
    ShoppingItemRow(
        item = ShoppingItem(
            name = "Mléko",
            quantity = "2 ks",
            checked = false
        ),
        onCheckedChange = {}
    )
}

