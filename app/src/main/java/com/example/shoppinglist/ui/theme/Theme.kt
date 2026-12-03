package com.example.shoppinglist.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import android.os.Build
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TextFieldColors

// Barevné schéma pro tmavý režim (zelená paleta)
private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF81C784),              // hlavní barva: tlačítka, zaškrtnutí
    onPrimary = Color(0xFF0B3D10),            // text/ikony na hlavní barvě
    primaryContainer = Color(0xFF1B5E20),     // pozadí štítku s počtem
    onPrimaryContainer = Color(0xFFC8E6C9),   // text ve štítku
    background = Color(0xFF101410),           // pozadí obrazovky
    onBackground = Color(0xFFE1E8DF),
    surface = Color(0xFF101410),              // povrchy (lišty, dialogy)
    onSurface = Color(0xFFE1E8DF),            // text na povrchu
    surfaceVariant = Color(0xFF2A322A),       // odškrtnuté položky
    surfaceContainer = Color(0xFF1A211A),     // běžné karty v seznamu
    outline = Color(0xFF8A938A)               // tlumený text, ohraničení
)

// Barevné schéma pro světlý režim
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF2E7D32),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFC8E6C9),
    onPrimaryContainer = Color(0xFF0B3D10),
    background = Color(0xFFF6FBF4),
    onBackground = Color(0xFF191C19),
    surface = Color(0xFFF6FBF4),
    onSurface = Color(0xFF191C19),
    surfaceVariant = Color(0xFFDDE5DB),
    surfaceContainer = Color(0xFFEAF2E8),
    outline = Color(0xFF727972)
)

@Composable
fun SharedShoppingListTheme(
    // Podle nastavení telefonu: tmavý nebo světlý režim
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamické barvy z tapety (Android 12+). Vypnuto, ať se použije naše paleta.
    // Kdybys je chtěl zpět, změň na true.
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    // Vybere schéma: dynamické (pokud je zapnuté a podporované), jinak naše
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

@Composable
fun authTextFieldColors(): TextFieldColors {
    val onPrimary = MaterialTheme.colorScheme.onPrimary

    val errorColor = Color(0xFFFFCDD2)
    return OutlinedTextFieldDefaults.colors(
        focusedTextColor = onPrimary,
        unfocusedTextColor = onPrimary,
        cursorColor = onPrimary,
        focusedBorderColor = onPrimary,
        unfocusedBorderColor = onPrimary.copy(alpha = 0.6f),
        focusedLabelColor = onPrimary,
        unfocusedLabelColor = onPrimary.copy(alpha = 0.7f),
        focusedLeadingIconColor = onPrimary,
        unfocusedLeadingIconColor = onPrimary.copy(alpha = 0.7f),

        focusedTrailingIconColor = onPrimary,
        unfocusedTrailingIconColor = onPrimary.copy(alpha = 0.7f),
        errorTextColor = onPrimary,
        errorCursorColor = errorColor,
        errorBorderColor = errorColor,
        errorLabelColor = errorColor,
        errorLeadingIconColor = errorColor,
        errorTrailingIconColor = errorColor,
        errorSupportingTextColor = errorColor
    )
}