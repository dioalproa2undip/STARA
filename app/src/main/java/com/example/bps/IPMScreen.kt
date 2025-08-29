// File: IPMScreen.kt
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


@Composable
fun IPMScreen() {
    val tahunList = (2020..2024).toList()
    var selectedTahun by remember { mutableIntStateOf(2024) }

    var dataIPm by remember { mutableStateOf<List<DataIpm>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Fetch API saat tahun berubah
    LaunchedEffect(selectedTahun) {
        try {
            isLoading = true
            errorMessage = null
            val response = withContext(Dispatchers.IO) {
                val call = RetrofitClient.apiService.getIPM(selectedTahun)
                call.execute().body() ?: emptyList()
            }
            dataIPm = response
        } catch (e: Exception) {
            Log.e("API_ERROR_IPM", e.message ?: "Unknown error")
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
            text = "📊 Indeks Pembangunan Manusia (IPM)",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4E342E)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Dropdown Tahun
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(modifier = Modifier.weight(1f)) {
                IPMTahunDropdown(
                    tahunList = tahunList,
                    selectedTahun = selectedTahun,
                    onTahunSelected = { selectedTahun = it }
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
                    dataIPm.forEach { ipm ->
                        IPMDataCard(IPMCardData("UHH", ipm.uhh.toInt(), Color(0xFF1565C0)))
                        IPMDataCard(IPMCardData("RLS", ipm.rls.toInt(), Color(0xFFD81B60)))
                        IPMDataCard(IPMCardData("HLS", ipm.hls.toInt(), Color(0xFF6A1B9A)))
                        IPMDataCard(IPMCardData("Pengeluaran", ipm.pengeluaran, Color(0xFF00897B)))
                        IPMDataCard(IPMCardData("Jumlah", ipm.jumlah, Color(0xFFEF6C00)))
                    }
                }
            }
        }
    }
}

// === CARD DATA & UI ===
data class IPMCardData(
    val title: String,
    val value: Int,
    val color: Color
)

@Composable
fun IPMDataCard(cardData: IPMCardData) {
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

// === DROPDOWN UNTUK TAHUN (KHUSUS IPM) ===
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IPMTahunDropdown(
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
            modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable)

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
