package com.example.libraryreg.model

import android.util.Patterns

enum class JenisAnggota(val label: String) {
    MAHASISWA("Mahasiswa"), DOSEN("Dosen"), STAF("Staf")
}

data class Member(
    val id: Int,
    val nama: String,
    val nim: String,
    val prodi: String,
    val alamat: String,
    val telepon: String,
    val email: String,
    val jenis: JenisAnggota
)

val daftarProdi = listOf(
    "Informatika", "Sistem Informasi", "Teknik Komputer",
    "Desain Komunikasi Visual", "Manajemen", "Akuntansi"
)

/** Pesan kesalahan per kolom. null berarti kolom valid. */
data class FormErrors(
    val nama: String? = null,
    val nim: String? = null,
    val prodi: String? = null,
    val alamat: String? = null,
    val telepon: String? = null,
    val email: String? = null
) {
    val valid: Boolean
        get() = listOf(nama, nim, prodi, alamat, telepon, email).all { it == null }
}

object MemberValidator {
    fun validate(
        nama: String, nim: String, prodi: String,
        alamat: String, telepon: String, email: String,
        nimSudahDipakai: (String) -> Boolean
    ): FormErrors = FormErrors(
        nama = if (nama.isBlank()) "Nama lengkap wajib diisi" else null,
        nim = when {
            nim.isBlank() -> "NIM/NIP wajib diisi"
            !nim.all { it.isDigit() } -> "NIM/NIP hanya boleh berisi angka"
            nimSudahDipakai(nim) -> "NIM/NIP sudah terdaftar"
            else -> null
        },
        prodi = if (prodi.isBlank()) "Program studi wajib dipilih" else null,
        alamat = if (alamat.isBlank()) "Alamat wajib diisi" else null,
        telepon = if (telepon.isBlank()) "Nomor telepon wajib diisi" else null,
        email = when {
            email.isBlank() -> "Email wajib diisi"
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Format email tidak valid"
            else -> null
        }
    )
}