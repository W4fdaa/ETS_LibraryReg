package com.example.libraryreg.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.libraryreg.model.*

@Composable
fun FormScreen(
    member: Member?,
    nimSudahDipakai: (String, Int?) -> Boolean,
    onBack: () -> Unit,
    onSave: (Member) -> Unit
) {
    var nama by remember { mutableStateOf(member?.nama ?: "") }
    var nim by remember { mutableStateOf(member?.nim ?: "") }
    var prodi by remember { mutableStateOf(member?.prodi ?: "") }
    var alamat by remember { mutableStateOf(member?.alamat ?: "") }
    var telepon by remember { mutableStateOf(member?.telepon ?: "") }
    var email by remember { mutableStateOf(member?.email ?: "") }
    var jenis by remember { mutableStateOf(member?.jenis ?: JenisAnggota.MAHASISWA) }
    var errors by remember { mutableStateOf(FormErrors()) }
    var menuProdi by remember { mutableStateOf(false) }

    AppScaffold(
        title = if (member == null) "Pendaftaran Anggota" else "Ubah Data Anggota",
        onBack = onBack
    ) { padding ->
        Column(
            Modifier.padding(padding).padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Field("Nama Lengkap", nama, errors.nama) { nama = it }
            Field("NIM / NIP", nim, errors.nim) { nim = it }

            Box {
                OutlinedButton(onClick = { menuProdi = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(prodi.ifEmpty { "Pilih program studi / unit" }, Modifier.weight(1f))
                    Icon(Icons.Default.ArrowDropDown, null)
                }
                DropdownMenu(menuProdi, { menuProdi = false }) {
                    daftarProdi.forEach { p ->
                        DropdownMenuItem(text = { Text(p) }, onClick = { prodi = p; menuProdi = false })
                    }
                }
            }
            errors.prodi?.let { Text(it, color = MaterialTheme.colorScheme.error) }

            Field("Alamat", alamat, errors.alamat) { alamat = it }
            Field("Nomor Telepon", telepon, errors.telepon) { telepon = it }
            Field("Email", email, errors.email) { email = it }

            Text("Jenis Keanggotaan", color = MaterialTheme.colorScheme.primary)
            Row(Modifier.fillMaxWidth()) {
                JenisAnggota.values().forEach { j ->
                    Row(
                        Modifier.selectable(selected = jenis == j, role = Role.RadioButton) { jenis = j }
                            .padding(end = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(selected = jenis == j, onClick = null)
                        Spacer(Modifier.width(4.dp))
                        Text(j.label)
                    }
                }
            }

            Button(
                onClick = {
                    val hasil = MemberValidator.validate(
                        nama.trim(), nim.trim(), prodi, alamat.trim(), telepon.trim(), email.trim()
                    ) { nimSudahDipakai(it, member?.id) }
                    errors = hasil
                    if (hasil.valid) {
                        onSave(
                            Member(
                                member?.id ?: 0, nama.trim(), nim.trim(), prodi,
                                alamat.trim(), telepon.trim(), email.trim(), jenis
                            )
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
            ) { Text(if (member == null) "Daftar" else "Simpan") }
        }
    }
}

@Composable
private fun Field(label: String, value: String, error: String?, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        singleLine = true,
        isError = error != null,
        supportingText = { error?.let { Text(it) } },
        modifier = Modifier.fillMaxWidth()
    )
}