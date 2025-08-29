package com.example.bps
import com.google.gson.annotations.SerializedName

data class TenagaUmur(
    val id: Int,
    val tahun: Int,
    @SerializedName("bekerja_laki_laki") val bekerjaLaki: Int,
    @SerializedName("bekerja_perempuan") val bekerjaPerempuan: Int,
    @SerializedName("pengangguran_laki_laki") val pengangguranLaki: Int,
    @SerializedName("pengangguran_perempuan") val pengangguranPerempuan: Int,
    val tpak: Double,
    val tkk: Double,
    val tpt: Double,
    val jumlah: Int
)
