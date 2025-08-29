package com.example.bps

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Locale

@Composable
fun LapanganKerjaUtamaProvinsiScreen() {
    val tahunList = (2020..2024).toList()
    var selectedTahun by remember { mutableIntStateOf(2024) }
    var dataTenagaUmur by remember { mutableStateOf<List<TenagaUmur>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Fetch API saat tahun berubah
    LaunchedEffect(selectedTahun) {
        try {
            isLoading = true
            errorMessage = null
            val response = withContext(Dispatchers.IO) {
                val call = RetrofitClient.apiService.getTenagaUmur(selectedTahun)
                call.execute().body() ?: emptyList()
            }
            dataTenagaUmur = response
        } catch (e: Exception) {
            Log.e("API_ERROR", e.message ?: "Unknown error")
            errorMessage = e.localizedMessage ?: "Terjadi kesalahan"
        } finally {
            isLoading = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFBF0))
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Judul utama
        Text(
            text = "📊 Statistik Ketenagakerjaan Kota Semarang",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3E2723)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Data berikut menampilkan jumlah penduduk bekerja, pengangguran, serta indikator ketenagakerjaan berdasarkan umur pada tahun $selectedTahun.",
            fontSize = 14.sp,
            color = Color(0xFF5D4037),
            lineHeight = 18.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        TahunDropdowno(
            tahunList = tahunList,
            selectedTahun = selectedTahun,
            onTahunSelected = { selectedTahun = it }
        )

        Spacer(modifier = Modifier.height(20.dp))

        when {
            isLoading -> Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color(0xFF4E342E))
            }
            errorMessage != null -> Text(
                text = "❌ Error: $errorMessage",
                color = Color.Red,
                fontWeight = FontWeight.SemiBold
            )

            else -> {
                // HEADER tabel
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF6D4C41))
                        .border(1.dp, Color.Gray)
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    TenagaHeaderCell("Bekerja Laki", 1f)
                    TenagaHeaderCell("Bekerja Perempuan", 1f)
                    TenagaHeaderCell("Pengangguran Laki", 1f)
                    TenagaHeaderCell("Pengangguran Perempuan", 1f)
                    TenagaHeaderCell("TPAK", 1f)
                    TenagaHeaderCell("TKK", 1f)
                    TenagaHeaderCell("TPT", 1f)
                    TenagaHeaderCell("Jumlah", 1f)
                }

                // ISI tabel
                dataTenagaUmur.forEachIndexed { index, item ->
                    val bgColor = if (index % 2 == 0) Color(0xFFFFFDE7) else Color(0xFFFFF8E1)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(bgColor)
                            .border(0.5.dp, Color.Gray)
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        TenagaDataCell(item.bekerjaLaki.toString(), 1f)
                        TenagaDataCell(item.bekerjaPerempuan.toString(), 1f)
                        TenagaDataCell(item.pengangguranLaki.toString(), 1f)
                        TenagaDataCell(item.pengangguranPerempuan.toString(), 1f)
                        TenagaDataCell(String.format(Locale.US, "%.2f", item.tpak), 1f)
                        TenagaDataCell(String.format(Locale.US, "%.2f", item.tkk), 1f)
                        TenagaDataCell(String.format(Locale.US, "%.2f", item.tpt), 1f)
                        TenagaDataCell(item.jumlah.toString(), 1f)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Bagian total + insight
                val totalBekerja = dataTenagaUmur.sumOf { it.bekerjaLaki + it.bekerjaPerempuan }
                val totalPengangguran = dataTenagaUmur.sumOf { it.pengangguranLaki + it.pengangguranPerempuan }
                val totalPenduduk = totalBekerja + totalPengangguran

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFE0B2))
                ) {
                    Column(
                        Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Ringkasan Tahun $selectedTahun", fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(6.dp))
                        Text("👷 Bekerja: $totalBekerja orang")
                        Text("📌 Pengangguran: $totalPengangguran orang")
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "👥 Total Penduduk Usia Kerja: $totalPenduduk",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Catatan literasi
                Text(
                    text = "ℹ️ Catatan: \nTPAK = Tingkat Partisipasi Angkatan Kerja\nTKK = Tingkat Kesempatan Kerja\nTPT = Tingkat Pengangguran Terbuka",
                    fontSize = 13.sp,
                    color = Color(0xFF4E342E),
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}

@Composable
fun RowScope.TenagaHeaderCell(text: String, weight: Float) {
    Text(
        text = text,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .weight(weight)
            .padding(horizontal = 4.dp)
    )
}

@Composable
fun RowScope.TenagaDataCell(text: String, weight: Float) {
    Text(
        text = text,
        fontSize = 12.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .weight(weight)
            .padding(horizontal = 4.dp),
        color = Color(0xFF3E2723)
    )
}

@Composable
fun TahunDropdowno(
    tahunList: List<Int>,
    selectedTahun: Int,
    onTahunSelected: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(
            onClick = { expanded = true },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color(0xFFEFEBE9)
            )
        ) {
            Text("Tahun: $selectedTahun", color = Color(0xFF4E342E))
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            tahunList.forEach { tahun ->
                DropdownMenuItem(
                    text = { Text(tahun.toString()) },
                    onClick = {
                        onTahunSelected(tahun)
                        expanded = false
                    }
                )
            }
        }
    }
}
