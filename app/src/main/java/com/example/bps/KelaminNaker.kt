package com.example.bps

import com.google.gson.annotations.SerializedName

data class TenagaKelamin(
    val id: Int,
    val tahun : Int,
    @SerializedName("bekerja_pria") val kerjaLaki: Int,
    @SerializedName("bekerja_wanita") val bekerjaWanita: Int,
    @SerializedName("pengangguran_pria") val kanggurPria: Int,
    @SerializedName("pengangguran_wanita") val kanggurWanita: Int,
    @SerializedName("sekolah_pria") val sekolahLaki: Int,
    @SerializedName("sekolah_wanita") val sekolahWanita: Int,
    @SerializedName("rt_pria") val rtPria: Int,
    @SerializedName("rt_wanita") val rtWanita:Int,
    @SerializedName("pengeluaran_pria") val keluarpria:Int,
    @SerializedName("pengeluaran_wanita") val keluarWanita:Int,
    val jumlah: Int,


)