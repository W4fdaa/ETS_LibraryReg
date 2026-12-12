package com.example.libraryreg.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.example.libraryreg.data.MemberStorage
import com.example.libraryreg.model.Member

class MemberViewModel(app: Application) : AndroidViewModel(app) {
    private val storage = MemberStorage(app)

    val members = mutableStateListOf<Member>().apply { addAll(storage.load()) }
    var query by mutableStateOf("")

    val hasilCari: List<Member>
        get() = if (query.isBlank()) emptyList() else members.filter {
            it.nama.contains(query, ignoreCase = true) || it.nim.contains(query, ignoreCase = true)
        }

    fun find(id: Int): Member? = members.firstOrNull { it.id == id }

    fun nimSudahDipakai(nim: String, kecualiId: Int?): Boolean =
        members.any { it.nim == nim && it.id != kecualiId }

    fun tambah(m: Member) {
        val id = (members.maxOfOrNull { it.id } ?: 0) + 1
        members.add(m.copy(id = id))
        storage.save(members)
    }

    fun ubah(m: Member) {
        val i = members.indexOfFirst { it.id == m.id }
        if (i >= 0) {
            members[i] = m
            storage.save(members)
        }
    }

    fun hapus(id: Int) {
        members.removeAll { it.id == id }
        storage.save(members)
    }
}