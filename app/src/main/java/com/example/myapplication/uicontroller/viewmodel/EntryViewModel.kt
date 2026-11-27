package com.example.myapplication.uicontroller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.myapplication.modeldata.DataSiswa
import com.example.myapplication.repositori.RepositoryDataSiswa
import retrofit2.Response

class EntryViewModel(private val repositoryDataSiswa: RepositoryDataSiswa): ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    /* Fungsi untuk memvalidasi input */
    private fun validasiInput(uiState: DetailsSiswa = uiStateSiswa.detailsSiswa): Boolean {
        return uiState.nama.isNotBlank() && uiState.alamat.isNotBlank() && uiState.telpon.isNotBlank()
    }

    fun updateUiState(detailsSiswa: DetailsSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailsSiswa = detailsSiswa,
            isEntryValid = validasiInput(detailsSiswa)
        )
    }

    /* Fungsi untuk menyimpan data yang di-entry */
    suspend fun addSiswa() {
        try {
            val dataToSend = uiStateSiswa.detailsSiswa.toDataSiswa()
            println("Mengirim data ke server: $dataToSend")
            val sip: Response<Void> = repositoryDataSiswa.postDataSiswa(dataToSend)
            println("Response server: code=${sip.code()}, isSuccessful=${sip.isSuccessful}")
            if (sip.isSuccessful) {
                println("Sukses Tambah Data : ${sip.message()}")
            } else {
                println("Gagal tambah data : ${sip.errorBody()?.string()}")
            }
        } catch (e: Exception) {
            println("Exception saat tambah data: ${e.message}")
            e.printStackTrace()
        }
    }
}

data class UIStateSiswa(
    val detailsSiswa: DetailsSiswa = DetailsSiswa(),
    val isEntryValid: Boolean = false
)

data class DetailsSiswa(
    val id: Int = 0,
    val nama: String = "",
    val alamat: String = "",
    val telpon: String = ""
)

fun DetailsSiswa.toDataSiswa(): DataSiswa = DataSiswa(
    id = id,
    nama = nama,
    alamat = alamat,
    telpon = telpon
)

fun DataSiswa.toUiStateSiswa(isEntryValid: Boolean = false): UIStateSiswa = UIStateSiswa(
    detailsSiswa = this.toDetailsSiswa(),
    isEntryValid = isEntryValid
)

fun DataSiswa.toDetailsSiswa(): DetailsSiswa = DetailsSiswa(
    id = id,
    nama = nama,
    alamat = alamat,
    telpon = telpon
)
