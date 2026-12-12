package com.example.libraryreg.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import com.example.libraryreg.model.JenisAnggota
import com.example.libraryreg.model.Member
import com.example.libraryreg.theme.LibraryRegTheme

private val contoh = listOf(
    Member(1, "Andi Pratama", "231001001", "Informatika", "Jl. Melati No. 1, Surabaya", "081234567001", "andi@email.com", JenisAnggota.MAHASISWA),
    Member(2, "Siti Aisyah", "231001002", "Sistem Informasi", "Jl. Mawar No. 5, Surabaya", "081234567002", "siti@email.com", JenisAnggota.MAHASISWA),
    Member(3, "Budi Santoso", "198501001", "Manajemen", "Jl. Kenanga No. 9, Sidoarjo", "081234567003", "budi@email.com", JenisAnggota.DOSEN),
    Member(4, "Rina Lestari", "231001003", "Akuntansi", "Jl. Anggrek No. 3, Surabaya", "081234567004", "rina@email.com", JenisAnggota.MAHASISWA)
)

@Preview(showBackground = true, showSystemUi = true, device = Devices.PIXEL_6, name = "1 Menu Utama")
@Composable
fun PreviewMenu() = LibraryRegTheme { MenuScreen({}, {}, {}, {}) }

@Preview(showBackground = true, showSystemUi = true, device = Devices.PIXEL_6, name = "2 Pendaftaran")
@Composable
fun PreviewForm() = LibraryRegTheme { FormScreen(null, { _, _ -> false }, {}, {}) }

@Preview(showBackground = true, showSystemUi = true, device = Devices.PIXEL_6, name = "3 Daftar Anggota")
@Composable
fun PreviewList() = LibraryRegTheme { ListScreen(contoh, {}, {}, {}) }

@Preview(showBackground = true, showSystemUi = true, device = Devices.PIXEL_6, name = "4 Pencarian")
@Composable
fun PreviewSearch() = LibraryRegTheme {
    SearchScreen("siti", contoh.filter { it.nama.contains("siti", true) }, {}, {}, {})
}

@Preview(showBackground = true, showSystemUi = true, device = Devices.PIXEL_6, name = "5 Kelola Data")
@Composable
fun PreviewManage() = LibraryRegTheme { ManageScreen(contoh, {}, {}, {}) }

@Preview(showBackground = true, showSystemUi = true, device = Devices.PIXEL_6, name = "6 Detail")
@Composable
fun PreviewDetail() = LibraryRegTheme { DetailScreen(contoh[1], {}, {}, {}) }

@Preview(showBackground = true, showSystemUi = true, device = Devices.PIXEL_6, name = "7 Ubah Data")
@Composable
fun PreviewEdit() = LibraryRegTheme { FormScreen(contoh[1], { _, _ -> false }, {}, {}) }