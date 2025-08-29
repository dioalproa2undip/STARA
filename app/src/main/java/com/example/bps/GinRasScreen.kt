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
fun GinRasScreen() {
    val tahunList = (2020..2024).toList()
    var selectedTahun by remember { mutableIntStateOf(2024) }

    var dataGiniData by remember { mutableStateOf<List<GiniData>>(emptyList()) }
    val kategoriList = listOf("Semua", "Penduduk Miskin", "Penduduk Miskin %", "Garis Kemiskinan", "Gini Rasio", "Jumlah")
    var selectedKategori by remember { mutableStateOf("Semua") }

    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Fetch API ketika tahun berubah
    LaunchedEffect(selectedTahun) {
        try {
            isLoading = true
            errorMessage = null
            val response = withContext(Dispatchers.IO) {
                val call: Call<List<GiniData>> = RetrofitClient.apiService.getGini(selectedTahun)
                val res: Response<List<GiniData>> = call.execute()
                res.body() ?: emptyList()
            }
            dataGiniData = response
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
            text = "📊 Gini Rasio Kota Semarang",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4E342E)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Dropdown Tahun + Kategori
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(modifier = Modifier.weight(1f)) {
                GiniTahunDropdown(
                    tahunList = tahunList,
                    selectedTahun = selectedTahun,
                    onTahunSelected = { selectedTahun = it }
                )
            }

            Box(modifier = Modifier.weight(1f)) {
                GiniKategoriDropdown(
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
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    dataGiniData.forEach { item ->
                        val cardItems = mutableListOf<GiniGenderCardData>()

                        if (selectedKategori == "Semua" || selectedKategori == "Penduduk Miskin") {
                            cardItems.add(
                                GiniGenderCardData("Penduduk Miskin", item.pendudukmiskin, Color(0xFF4E342E), "Orang")
                            )
                        }
                        if (selectedKategori == "Semua" || selectedKategori == "Penduduk Miskin %") {
                            cardItems.add(
                                GiniGenderCardData("Penduduk Miskin %", item.pendudukmiskinpersen, Color(0xFF6A1B9A), "%")
                            )
                        }
                        if (selectedKategori == "Semua" || selectedKategori == "Garis Kemiskinan") {
                            cardItems.add(
                                GiniGenderCardData("Garis Kemiskinan", item.garismiskin, Color(0xFF0277BD), "Rp")
                            )
                        }
                        if (selectedKategori == "Semua" || selectedKategori == "Gini Rasio") {
                            cardItems.add(
                                GiniGenderCardData("Gini Rasio", item.giniras, Color(0xFF2E7D32), "Indeks")
                            )
                        }
                        if (selectedKategori == "Semua" || selectedKategori == "Jumlah") {
                            cardItems.add(
                                GiniGenderCardData("Jumlah", item.jumlah, Color(0xFFD84315), "Orang")
                            )
                        }

                        cardItems.forEach { data ->
                            GiniGenderDataCard(cardData = data)
                        }
                    }
                }
            }
        }
    }
}

// --- Data class untuk Card ---
data class GiniGenderCardData(
    val title: String,
    val value: Any,
    val color: Color,
    val group: String
)

@Composable
fun GiniGenderDataCard(cardData: GiniGenderCardData) {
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
fun GiniTahunDropdown(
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

// --- Dropdown Kategori ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GiniKategoriDropdown(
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
