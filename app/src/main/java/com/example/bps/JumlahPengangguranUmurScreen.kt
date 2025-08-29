package com.example.bps

import android.util.Log
import androidx.compose.foundation.background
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JumlahPengangguranUmurScreen() {
    val tahunList = (2020..2024).toList()
    var selectedTahun by remember { mutableIntStateOf(2024) }

    // Filter kategori
    val kategoriList = listOf("Semua", "Bekerja", "Pengangguran", "Sekolah", "RT", "Lain")
    var selectedKategori by remember { mutableStateOf("Semua") }

    var dataTenagaKelamin by remember { mutableStateOf<List<TenagaKelamin>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Fetch API saat tahun berubah
    LaunchedEffect(selectedTahun) {
        try {
            isLoading = true
            errorMessage = null
            val response = withContext(Dispatchers.IO) {
                val call = RetrofitClient.apiService.getNaker(selectedTahun)
                call.execute().body() ?: emptyList()
            }
            dataTenagaKelamin = response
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
            .background(Color(0xFFFDF7E4))
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "📊 Jumlah Usia Kerja Kota Semarang",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4E342E)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Filter tahun + kategori
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(modifier = Modifier.weight(1f)) {
                NakerTahunDropdown(
                    tahunList = tahunList,
                    selectedTahun = selectedTahun,
                    onTahunSelected = { selectedTahun = it }
                )
            }

            Box(modifier = Modifier.weight(1f)) {
                NakerKategoriDropdown(
                    kategoriList = kategoriList,
                    selectedKategori = selectedKategori,
                    onKategoriSelected = { selectedKategori = it }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when {
            isLoading -> {
                CircularProgressIndicator(color = Color(0xFF4E342E))
            }

            errorMessage != null -> {
                Text(
                    text = "Error: $errorMessage",
                    color = Color.Red,
                    fontWeight = FontWeight.SemiBold
                )
            }

            else -> {
                // Hitung total tiap kategori
                val totalKerjaPria = dataTenagaKelamin.sumOf { it.kerjaLaki }
                val totalKerjaWanita = dataTenagaKelamin.sumOf { it.bekerjaWanita }
                val totalPenganggurPria = dataTenagaKelamin.sumOf { it.kanggurPria }
                val totalPenganggurWanita = dataTenagaKelamin.sumOf { it.kanggurWanita }
                val totalSekolahPria = dataTenagaKelamin.sumOf { it.sekolahLaki }
                val totalSekolahWanita = dataTenagaKelamin.sumOf { it.sekolahWanita }
                val totalRTPria = dataTenagaKelamin.sumOf { it.rtPria }
                val totalRTWanita = dataTenagaKelamin.sumOf { it.rtWanita }
                val totalLainPria = dataTenagaKelamin.sumOf { it.keluarpria }
                val totalLainWanita = dataTenagaKelamin.sumOf { it.keluarWanita }
                val total = dataTenagaKelamin.sumOf { it.jumlah }

                val dataCards = listOf(
                    CardDataA("👨 Bekerja Pria", totalKerjaPria, Color(0xFF1565C0), "Bekerja"),
                    CardDataA("👩 Bekerja Wanita", totalKerjaWanita, Color(0xFFD81B60), "Bekerja"),
                    CardDataA("🧍 Penganggur Pria", totalPenganggurPria, Color(0xFF6A1B9A), "Pengangguran"),
                    CardDataA("🧍‍♀ Penganggur Wanita", totalPenganggurWanita, Color(0xFF00897B), "Pengangguran"),
                    CardDataA("👨 Sekolah Pria", totalSekolahPria, Color(0xFF00838F), "Sekolah"),
                    CardDataA("👩 Sekolah Wanita", totalSekolahWanita, Color(0xFFAD1457), "Sekolah"),
                    CardDataA("👨 RT Pria", totalRTPria, Color(0xFF6D4C41), "RT"),
                    CardDataA("👩 RT Wanita", totalRTWanita, Color(0xFF8D6E63), "RT"),
                    CardDataA("👨 Lain Pria", totalLainPria, Color(0xFF558B2F), "Lain"),
                    CardDataA("👩 Lain Wanita", totalLainWanita, Color(0xFF2E7D32), "Lain"),
                    CardDataA("👥 Total", total, Color(0xFFEF6C00), "Semua")
                )

                // Filter data sesuai kategori
                val filteredCards = if (selectedKategori == "Semua") {
                    dataCards
                } else {
                    dataCards.filter { it.group == selectedKategori }
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    filteredCards.forEach { card ->
                        DataCardA(card)
                    }
                }
            }
        }
    }
}

data class CardDataA(
    val title: String,
    val value: Int,
    val color: Color,
    val group: String
)

@Composable
fun DataCardA(cardData: CardDataA) {
    Card(
        colors = CardDefaults.cardColors(containerColor = cardData.color.copy(alpha = 0.1f)),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(cardData.title, fontWeight = FontWeight.Bold, color = cardData.color)
            Spacer(modifier = Modifier.height(4.dp))
            Text(cardData.value.toString(), fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NakerKategoriDropdown(
    kategoriList: List<String>,
    selectedKategori: String,
    onKategoriSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedKategori,
            onValueChange = {},
            readOnly = true,
            label = { Text("Kategori") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            kategoriList.forEach { kategori ->
                DropdownMenuItem(
                    text = { Text(kategori) },
                    onClick = {
                        onKategoriSelected(kategori)
                        expanded = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NakerTahunDropdown(
    tahunList: List<Int>,
    selectedTahun: Int,
    onTahunSelected: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedTahun.toString(),
            onValueChange = {},
            readOnly = true,
            label = { Text("Tahun") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor()
        )
        ExposedDropdownMenu(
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
