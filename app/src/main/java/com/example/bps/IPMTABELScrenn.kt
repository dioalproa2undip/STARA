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
fun IPMTABELScreen() {
    val tahunList = (2020..2024).toList()
    var selectedTahun by remember { mutableIntStateOf(2024) }

    // Filter kategori
    val kategoriList = listOf("Semua", "UHH", "RLS", "HLS", "Pengeluaran", "IPG")
    var selectedKategori by remember { mutableStateOf("Semua") }

    var dataList by remember { mutableStateOf<List<DataIdg>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Fetch API saat tahun berubah
    LaunchedEffect(selectedTahun) {
        try {
            isLoading = true
            errorMessage = null
            val response = withContext(Dispatchers.IO) {
                val call: Call<List<DataIdg>> = RetrofitClient.apiService.getIPG(selectedTahun)
                val res: Response<List<DataIdg>> = call.execute()
                res.body() ?: emptyList()
            }
            dataList = response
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
            text = "📊 Indeks Pembangunan Gender Kota Semarang",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4E342E)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Dropdown filter tahun + kategori
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(modifier = Modifier.weight(1f)) {
                IPGTahunDropdown(
                    tahunList = tahunList,
                    selectedTahun = selectedTahun,
                    onTahunSelected = { selectedTahun = it }
                )
            }

            Box(modifier = Modifier.weight(1f)) {
                IPGKategoriDropdown(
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
                // Konversi data jadi CardData
                val cards = dataList.flatMap { item ->
                    listOf(
                        CardData("👨 UHH Pria", item.uhhpria.toInt(), Color(0xFF1565C0), "UHH"),
                        CardData("👩 UHH Wanita", item.uhhwanita.toInt(), Color(0xFFD81B60), "UHH"),
                        CardData("👨 RLS Pria", item.rlspria.toInt(), Color(0xFF6A1B9A), "RLS"),
                        CardData("👩 RLS Wanita", item.rlswanita.toInt(), Color(0xFF00897B), "RLS"),
                        CardData("👨 HLS Pria", item.hlspria.toInt(), Color(0xFF00838F), "HLS"),
                        CardData("👩 HLS Wanita", item.hlswanita.toInt(), Color(0xFFAD1457), "HLS"),
                        CardData("👨 Pengeluaran Pria", item.pengeluaranpria, Color(0xFF6D4C41), "Pengeluaran"),
                        CardData("👩 Pengeluaran Wanita", item.pengeluaranwanita, Color(0xFF8D6E63), "Pengeluaran"),
                        CardData("📊 IPG", item.jumlah, Color(0xFFEF6C00), "IPG")
                    )
                }

                // Filter kategori
                val filteredCards = if (selectedKategori == "Semua") {
                    cards
                } else {
                    cards.filter { it.group == selectedKategori }
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    filteredCards.forEach { card ->
                        DataCard(card)
                    }
                }
            }
        }
    }
}

// --- CardData reuse ---
data class CardData(
    val title: String,
    val value: Int,
    val color: Color,
    val group: String
)

@Composable
fun DataCard(cardData: CardData) {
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

// --- Dropdown Tahun & Kategori ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IPGKategoriDropdown(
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
fun IPGTahunDropdown(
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
