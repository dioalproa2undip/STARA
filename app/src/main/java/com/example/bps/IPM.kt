package com.example.bps
import com.google.gson.annotations.SerializedName

data class DataIpm(
    val id: Int,
    val tahun: Int,
    @SerializedName("UHH") val uhh: Float,
    @SerializedName("RLS") val rls: Float,
    @SerializedName("HLS") val hls: Float,
    @SerializedName("Pengeluaran") val pengeluaran: Int,
    val jumlah: Int
)
