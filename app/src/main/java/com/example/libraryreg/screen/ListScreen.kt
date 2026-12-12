package com.example.libraryreg.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.libraryreg.model.Member

@Composable
fun ListScreen(
    members: List<Member>,
    onBack: () -> Unit,
    onAdd: () -> Unit,
    onDetail: (Member) -> Unit
) {
    AppScaffold(
        title = "Daftar Anggota",
        onBack = onBack,
        fab = {
            FloatingActionButton(onClick = onAdd) { Icon(Icons.Default.Add, "Tambah anggota") }
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(horizontal = 16.dp)) {
            JumlahText("Jumlah anggota: ${members.size}")
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 90.dp)
            ) {
                items(members, key = { it.id }) { m ->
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