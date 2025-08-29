package com.example.bps

import com.google.gson.annotations.SerializedName

data class InflasiData(
    val id: Int,
    val tahun: Int,
    val bulan: String,
    val kategori: String,
    val ihk: Float,
    @SerializedName("inflasi_komulatif") val komulatif: Float,
    val andil: Int
)