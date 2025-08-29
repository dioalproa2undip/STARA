package com.example.bps

import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.Call


interface ApiService {

        @GET("penduduk-umur")
        fun getPendudukUmur(@Query("tahun") tahun: Int): Call<List<PendudukUmur>>

        @GET("penduduk")
        fun getPenduduk(@Query("tahun") tahun: Int): Call<List<PendudukKecamatan>>

        @GET("penduduk-jateng")
        fun getPendudukJateng(@Query("tahun") tahun: Int): Call<List<PendudukJateng>>

        @GET("umur-tenaga/tenaga-kerja")
        fun getTenagaUmur(@Query("tahun") tahun: Int): Call<List<TenagaUmur>>



        @GET("tenaga-kelamin")
        fun getNaker(@Query("tahun") tahun: Int): Call<List<TenagaKelamin>>

        @GET("ipm")
        fun getIPM(@Query("tahun") tahun: Int): Call<List<DataIpm>>

        @GET("ipg")
        fun getIPG(@Query("tahun") tahun: Int): Call<List<DataIdg>>

        @GET("idg")
        fun getIDG(@Query("tahun") tahun: Int): Call<List<DataIpg>>

        @GET("gini-rasio")
        fun getGini(@Query("tahun") tahun: Int): Call<List<GiniData>>

        @GET("inflasi")
        fun getInflasi(@Query("tahun") tahun: Int): Call<List<InflasiData>>

        @GET("pendidikan-laki")
        fun getPendidikan(@Query("tahun") tahun: Int): Call<List<PendidikanLaki>>

        @GET("pendidikan-apm")
        fun getAPM(@Query("tahun") tahun: Int): Call<List<APMData>>


    }



