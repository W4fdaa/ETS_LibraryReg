package com.example.libraryreg.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.libraryreg.theme.Biru

@Composable
fun MenuScreen(
    onDaftar: () -> Unit,
    onList: () -> Unit,
    onCari: () -> Unit,
    onKelola: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().statusBarsPadding().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(24.dp))
        Icon(Icons.Default.MenuBook, null, tint = Biru, modifier = Modifier.size(64.dp))
        Text("LibraryReg", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Biru)
        Text(
            "Aplikasi Pendaftaran Anggota Perpustakaan",
            fontSize = 13.sp, textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 4.dp, bottom = 28.dp)
        )
        MenuItem("Pendaftaran Anggota", Icons.Default.Person, Color(0xFF2F6FDE), onDaftar)
        MenuItem("Daftar Anggota", Icons.Default.People, Color(0xFF2E9E5B), onList)
        MenuItem("Pencarian Data", Icons.Default.Search, Color(0xFFF5A623), onCari)
        MenuItem("Kelola Data", Icons.Default.Settings, Color(0xFF7B5CD6), onKelola)
    }
}

@Composable
private fun MenuItem(label: String, icon: ImageVector, warna: Color, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.secondaryContainer)
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(46.dp).clip(RoundedCornerShape(14.dp)).background(warna),
            contentAlignment = Alignment.Center
        ) { Icon(icon, null, tint = Color.White) }
        Spacer(Modifier.width(14.dp))
        Text(label, fontWeight = FontWeight.Medium, fontSize = 16.sp)
    }
}