package com.example.bps

import com.google.gson.annotations.SerializedName

data class DataIdg(
    val id: Int,
    val tahun: Int,
    @SerializedName("UHH_Pria") val uhhpria: Float,
    @SerializedName("UHH_Wanita") val uhhwanita: Float,
    @SerializedName("RLS_Pria") val rlspria: Float,
    @SerializedName("RLS_Wanita") val rlswanita: Float,
    @SerializedName("HLS_Pria") val hlspria: Float,
    @SerializedName("HLS_Wanita") val hlswanita: Float,
    @SerializedName("Pengeluaran_Pria") val pengeluaranpria: Int,
    @SerializedName("Pengeluaran_Wanita") val pengeluaranwanita: Int,
    val jumlah: Int
)