package com.example.libraryreg.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.libraryreg.model.Member

@Composable
fun SearchScreen(
    query: String,
    hasil: List<Member>,
    onQueryChange: (String) -> Unit,
    onBack: () -> Unit,
    onDetail: (Member) -> Unit
) {
    AppScaffold(title = "Pencarian Data", onBack = onBack) { padding ->
        Column(Modifier.padding(padding).padding(horizontal = 16.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = { Text("Cari nama atau nomor induk...") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { onQueryChange("") }) {
                            Icon(Icons.Default.Close, "Hapus pencarian")
                        }
                    }
                }
            )
            when {
                query.isBlank() -> Text("Ketik nama atau nomor induk anggota.", Modifier.padding(top = 16.dp))
                hasil.isEmpty() -> Text("Anggota tidak ditemukan.", Modifier.padding(top = 16.dp))
                else -> {
                    JumlahText("Hasil pencarian: ${hasil.size} anggota")
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(hasil, key = { it.id }) { m ->
                            MemberCard(m) {
                                IconButton(onClick = { onDetail(m) }) {
                                    Icon(Icons.Default.Visibility, "Lihat detail")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}