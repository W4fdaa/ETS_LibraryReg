package com.example.libraryreg.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.libraryreg.model.Member

@Composable
fun DetailScreen(member: Member, onBack: () -> Unit, onEdit: () -> Unit, onDelete: () -> Unit) {
    var dialog by remember { mutableStateOf(false) }
    val baris = listOf(
        "Nama" to member.nama, "No. Induk" to member.nim, "Program Studi" to member.prodi,
        "Alamat" to member.alamat, "Telepon" to member.telepon, "Email" to member.email,
        "Keanggotaan" to member.jenis.label
    )

    AppScaffold(title = "Detail Anggota", onBack = onBack) { padding ->
        Column(
            Modifier.padding(padding).padding(horizontal = 16.dp).verticalScroll(rememberScrollState())
        ) {
            Card(
                Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    baris.forEachIndexed { i, (label, nilai) ->
                        Row(Modifier.fillMaxWidth().padding(vertical = 10.dp)) {
                            Text(label, Modifier.width(120.dp))
                            Text(nilai, Modifier.weight(1f), fontWeight = FontWeight.Medium)
                        }
                        if (i < baris.lastIndex) HorizontalDivider()
                    }
                }
            }
            Row(
                Modifier.fillMaxWidth().padding(top = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(onClick = onEdit, modifier = Modifier.weight(1f)) { Text("Edit") }
                Button(onClick = { dialog = true }, modifier = Modifier.weight(1f)) { Text("Hapus") }
            }
        }
    }

    if (dialog) {
        ConfirmDeleteDialog(
            member.nama,
            onConfirm = { dialog = false; onDelete() },
            onDismiss = { dialog = false }
        )
    }
}