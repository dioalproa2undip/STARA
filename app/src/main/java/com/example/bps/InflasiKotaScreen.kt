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
import retrofit2.Call
import retrofit2.Response

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InflasiKotaScreen() {
    val tahunList = (2020..2024).toList()
    var selectedTahun by remember { mutableIntStateOf(2024) }

    val bulanList = listOf(
        "Semua", "Januari", "Februari", "Maret", "April", "Mei", "Juni",
        "Juli", "Agustus", "September", "Oktober", "November", "Desember"
    )
    var selectedBulan by remember { mutableStateOf("Semua") }

    val kategoriList = listOf("Semua", "IHK", "Inflasi Komulatif", "Andil")
    var selectedKategori by remember { mutableStateOf("Semua") }

    var dataInflasi by remember { mutableStateOf<List<InflasiData>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Fetch API ketika tahun berubah
    LaunchedEffect(selectedTahun) {
        try {
            isLoading = true
            errorMessage = null
            val response = withContext(Dispatchers.IO) {
                val call: Call<List<InflasiData>> = RetrofitClient.apiService.getInflasi(selectedTahun)
                val res: Response<List<InflasiData>> = call.execute()
                res.body() ?: emptyList()
            }
            dataInflasi = response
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
            .background(Color(0xFFEAF6FF))
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "📊 Data Inflasi Kota Semarang",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0D47A1)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Dropdown Tahun + Bulan + Kategori
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(modifier = Modifier.weight(1f)) {
                InflasiTahunDropdown(
                    tahunList = tahunList,
                    selectedTahun = selectedTahun,
                    onTahunSelected = { selectedTahun = it }
                )
            }

            Box(modifier = Modifier.weight(1f)) {
                InflasiBulanDropdown(
                    bulanList = bulanList,
                    selectedBulan = selectedBulan,
                    onBulanSelected = { selectedBulan = it }
                )
            }

            Box(modifier = Modifier.weight(1f)) {
                InflasiKategoriDropdown(
                    kategoriList = kategoriList,
                    selectedKategori = selectedKategori,
                    onKategoriSelected = { selectedKategori = it }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when {
            isLoading -> {
                CircularProgressIndicator(color = Color(0xFF0D47A1))
            }

            errorMessage != null -> {
                Text(
                    text = "Error: $errorMessage",
                    color = Color.Red,
                    fontWeight = FontWeight.SemiBold
                )
            }

            else -> {
                val filteredData = dataInflasi.filter {
                    (selectedBulan == "Semua" || it.bulan.equals(selectedBulan, ignoreCase = true))
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    filteredData.forEach { item ->
                        val cardItems = mutableListOf<InflasiCardData>()

                        if (selectedKategori == "Semua" || selectedKategori == "IHK") {
                            cardItems.add(
                                InflasiCardData("IHK", item.ihk, Color(0xFF0277BD), "Indeks")
                            )
                        }
                        if (selectedKategori == "Semua" || selectedKategori == "Inflasi Komulatif") {
                            cardItems.add(
                                InflasiCardData("Inflasi Komulatif", item.komulatif, Color(0xFFD84315), "%")
                            )
                        }
                        if (selectedKategori == "Semua" || selectedKategori == "Andil") {
                            cardItems.add(
                                InflasiCardData("Andil", item.andil, Color(0xFF2E7D32), "Poin")
                            )
                        }

                        cardItems.forEach { data ->
                            InflasiDataCard(cardData = data)
                        }
                    }
                }
            }
        }
    }
}

// --- Data class untuk Card ---
data class InflasiCardData(
    val title: String,
    val value: Any,
    val color: Color,
    val group: String
)

@Composable
fun InflasiDataCard(cardData: InflasiCardData) {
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
            Spacer(modifier = Modifier.height(2.dp))
            Text(cardData.group, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

// --- Dropdown Tahun ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InflasiTahunDropdown(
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

// --- Dropdown Bulan ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InflasiBulanDropdown(
    bulanList: List<String>,
    selectedBulan: String,
    onBulanSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedBulan,
            onValueChange = {},
            readOnly = true,
            label = { Text("Bulan") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            bulanList.forEach { bulan ->
                DropdownMenuItem(
                    text = { Text(bulan) },
                    onClick = {
                        onBulanSelected(bulan)
                        expanded = false
                    }
                )
            }
        }
    }
}

// --- Dropdown Kategori ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InflasiKategoriDropdown(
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
