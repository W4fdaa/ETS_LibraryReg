package com.example.libraryreg.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Biru = Color(0xFF0B57B7)
val BiruMuda = Color(0xFFD6E3FF)
val KartuBiru = Color(0xFFE9EEF8)
val Merah = Color(0xFFBA1A1A)

private val Skema = lightColorScheme(
    primary = Biru,
    onPrimary = Color.White,
    primaryContainer = BiruMuda,
    onPrimaryContainer = Color(0xFF001B3E),
    secondaryContainer = KartuBiru,
    onSecondaryContainer = Color(0xFF1A1C1E),
    background = Color(0xFFFDFBFF),
    surface = Color(0xFFFDFBFF),
    error = Merah
)

@Composable
fun LibraryRegTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Skema, content = content)
}