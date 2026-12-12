package com.example.libraryreg.data

import android.content.Context
import com.example.libraryreg.model.JenisAnggota
import com.example.libraryreg.model.Member
import org.json.JSONArray
import org.json.JSONObject

class MemberStorage(context: Context) {
    private val prefs = context.getSharedPreferences("libraryreg", Context.MODE_PRIVATE)

    fun load(): List<Member> {
        val raw = prefs.getString(KEY, null)
        if (raw == null) {
            val awal = dataAwal()
            save(awal)
            return awal
        }
        return try {
            val arr = JSONArray(raw)
            (0 until arr.length()).map {
                val o = arr.getJSONObject(it)
                Member(
                    id = o.getInt("id"),
                    nama = o.getString("nama"),
                    nim = o.getString("nim"),
                    prodi = o.getString("prodi"),
                    alamat = o.getString("alamat"),
                    telepon = o.getString("telepon"),
                    email = o.getString("email"),
                    jenis = JenisAnggota.valueOf(o.getString("jenis"))
                )
            }
        } catch (e: Exception) {
            dataAwal()
        }
    }

    fun save(list: List<Member>) {
        val arr = JSONArray()
        list.forEach {
            arr.put(
                JSONObject()
                    .put("id", it.id).put("nama", it.nama).put("nim", it.nim)
                    .put("prodi", it.prodi).put("alamat", it.alamat)
                    .put("telepon", it.telepon).put("email", it.email)
                    .put("jenis", it.jenis.name)
            )
        }
        prefs.edit().putString(KEY, arr.toString()).apply()
    }

    private fun dataAwal() = listOf(
        Member(1, "Andi Pratama", "231001001", "Informatika", "Jl. Melati No. 1, Surabaya", "081234567001", "andi@email.com", JenisAnggota.MAHASISWA),
        Member(2, "Siti Aisyah", "231001002", "Sistem Informasi", "Jl. Mawar No. 5, Surabaya", "081234567002", "siti@email.com", JenisAnggota.MAHASISWA),
        Member(3, "Budi Santoso", "198501001", "Manajemen", "Jl. Kenanga No. 9, Sidoarjo", "081234567003", "budi@email.com", JenisAnggota.DOSEN),
        Member(4, "Rina Lestari", "231001003", "Akuntansi", "Jl. Anggrek No. 3, Surabaya", "081234567004", "rina@email.com", JenisAnggota.MAHASISWA)
    )

    private companion object { const val KEY = "members" }
}
