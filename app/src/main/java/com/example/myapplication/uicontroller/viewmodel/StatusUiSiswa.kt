package com.example.myapplication.uicontroller.viewmodel

import com.example.myapplication.modeldata.DataSiswa

sealed interface StatusUiSiswa {
    data class Success(val siswa: List<DataSiswa> = listOf()) : StatusUiSiswa
    object Error : StatusUiSiswa
    object Loading : StatusUiSiswa
}
