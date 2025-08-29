package com.example.bps

import com.google.gson.annotations.SerializedName

data class GiniData(
    val id: Int,
    val tahun: Int,
    @SerializedName("penduduk_miskin") val pendudukmiskin: Int,
    @SerializedName("penduduk_miskin_persen") val pendudukmiskinpersen: Float,
    @SerializedName("garis_kemiskinan") val garismiskin: Int,
    @SerializedName("gini_rasio") val giniras: Float,
    val jumlah: Int
)