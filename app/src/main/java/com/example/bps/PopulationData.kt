package com.example.bps

import com.google.gson.annotations.SerializedName

data class PendudukUmur(
    val id: Int,
    val tahun: Int,
    val umur: String,
    @SerializedName("laki_laki") val lakiLaki: Int,
    @SerializedName("perempuan") val perempuan: Int,
    val jumlah: Int
)
