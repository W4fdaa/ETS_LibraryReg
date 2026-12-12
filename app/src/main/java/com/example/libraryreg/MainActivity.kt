package com.example.libraryreg

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.example.libraryreg.screen.*
import com.example.libraryreg.theme.LibraryRegTheme
import com.example.libraryreg.viewmodel.MemberViewModel

sealed interface Screen {
    object Menu : Screen
    object Daftar : Screen
    object Cari : Screen
    object Kelola : Screen
    data class Form(val editId: Int?, val dari: Screen) : Screen
    data class Detail(val id: Int, val dari: Screen) : Screen
}

private fun Screen.induk(): Screen = when (this) {
    is Screen.Form -> dari
    is Screen.Detail -> dari
    else -> Screen.Menu
}

class MainActivity : ComponentActivity() {
    private val vm: MemberViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LibraryRegTheme {
                Surface { LibraryRegApp(vm) }
            }
        }
    }
}

@Composable
fun LibraryRegApp(vm: MemberViewModel) {
    var screen by remember { mutableStateOf<Screen>(Screen.Menu) }
    val context = LocalContext.current

    BackHandler(enabled = screen != Screen.Menu) { screen = screen.induk() }

    when (val s = screen) {
        Screen.Menu -> MenuScreen(
            onDaftar = { screen = Screen.Form(null, Screen.Menu) },
            onList = { screen = Screen.Daftar },
            onCari = { screen = Screen.Cari },
            onKelola = { screen = Screen.Kelola }
        )

        Screen.Daftar -> ListScreen(
            members = vm.members,
            onBack = { screen = Screen.Menu },
            onAdd = { screen = Screen.Form(null, Screen.Daftar) },
            onDetail = { screen = Screen.Detail(it.id, Screen.Daftar) }
        )

        Screen.Cari -> SearchScreen(
            query = vm.query,
            hasil = vm.hasilCari,
            onQueryChange = { vm.query = it },
            onBack = { screen = Screen.Menu },
            onDetail = { screen = Screen.Detail(it.id, Screen.Cari) }
        )

        Screen.Kelola -> ManageScreen(
            members = vm.members,
            onBack = { screen = Screen.Menu },
            onEdit = { screen = Screen.Form(it.id, Screen.Kelola) },
            onDelete = { vm.hapus(it.id) }
        )

        is Screen.Form -> FormScreen(
            member = s.editId?.let { vm.find(it) },
            nimSudahDipakai = vm::nimSudahDipakai,
            onBack = { screen = s.dari },
            onSave = { m ->
                if (s.editId == null) {
                    vm.tambah(m)
                    Toast.makeText(context, "Pendaftaran berhasil", Toast.LENGTH_SHORT).show()
                    screen = Screen.Daftar
                } else {
                    vm.ubah(m)
                    Toast.makeText(context, "Data berhasil diubah", Toast.LENGTH_SHORT).show()
                    screen = s.dari
                }
            }
        )

        is Screen.Detail -> {
            val m = vm.find(s.id)
            if (m == null) {
                screen = s.dari
            } else {
                DetailScreen(
                    member = m,
                    onBack = { screen = s.dari },
                    onEdit = { screen = Screen.Form(m.id, s) },
                    onDelete = { vm.hapus(m.id); screen = s.dari }
                )
            }
        }
    }
}