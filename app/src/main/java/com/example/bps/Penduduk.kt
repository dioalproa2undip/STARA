package com.example.bps
import com.google.gson.annotations.SerializedName
data class PendudukKecamatan(
    val id: Int,
    val tahun: Int,
    val kecamatan: String,
    @SerializedName("laki_laki") val lakiLaki: Int,
    @SerializedName("perempuan") val perempuan: Int,
    @SerializedName("jumlah_penduduk") val jumlah: Int
)

