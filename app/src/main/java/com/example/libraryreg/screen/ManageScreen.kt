package com.example.libraryreg.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.libraryreg.model.Member
import com.example.libraryreg.theme.Merah

@Composable
fun ManageScreen(
    members: List<Member>,
    onBack: () -> Unit,
    onEdit: (Member) -> Unit,
    onDelete: (Member) -> Unit
) {
    var target by remember { mutableStateOf<Member?>(null) }

    AppScaffold(title = "Kelola Data", onBack = onBack) { padding ->
        Column(Modifier.padding(padding).padding(horizontal = 16.dp)) {
            Text("Edit atau hapus data anggota", Modifier.padding(vertical = 8.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(members, key = { it.id }) { m ->
                    MemberCard(m) {
                        IconButton(onClick = { onEdit(m) }) { Icon(Icons.Default.Edit, "Edit") }
                        IconButton(onClick = { target = m }) {
                            Icon(Icons.Default.Delete, "Hapus", tint = Merah)
                        }
                    }
                }
            }
        }
    }

    target?.let { m ->
        ConfirmDeleteDialog(
            nama = m.nama,
            onConfirm = { onDelete(m); target = null },
            onDismiss = { target = null }
        )
    }
}