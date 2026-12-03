package com.example.shoppinglist.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R


@Composable
fun AuthLogo(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.logo_cropped),
        contentDescription = null,
        modifier = modifier.size(120.dp)
    )
}