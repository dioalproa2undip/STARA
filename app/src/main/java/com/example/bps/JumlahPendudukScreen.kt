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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun JumlahPendudukScreen() {
    val tahunList = (2020..2024).toList()
    var selectedTahun by remember { mutableIntStateOf(2024) }

    var dataPenduduk by remember { mutableStateOf<List<PendudukKecamatan>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Fetch API saat tahun berubah
    LaunchedEffect(selectedTahun) {
        try {
            isLoading = true
            errorMessage = null
            val response = withContext(Dispatchers.IO) {
                val call = RetrofitClient.apiService.getPenduduk(selectedTahun)
                call.execute().body() ?: emptyList()
            }
            dataPenduduk = response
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
            text = "Jumlah Penduduk Kota Semarang",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4E342E)
        )

        Spacer(modifier = Modifier.height(12.dp))

        TahunDropdown(
            tahunList = tahunList,
            selectedTahun = selectedTahun,
            onTahunSelected = { selectedTahun = it }
        )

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
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFD7CCC8))
                        .padding(vertical = 8.dp)
                ) {
                    HeaderCell("Kecamatan", 1.5f)
                    HeaderCell("Laki-Laki", 1f)
                    HeaderCell("Perempuan", 1f)
                    HeaderCell("Total", 1f)
                }

                dataPenduduk.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(0.5.dp, Color.Gray)
                            .padding(vertical = 6.dp)
                    ) {
                        DataCell(item.kecamatan, 1.5f)
                        DataCell(item.lakiLaki.toString(), 1f)
                        DataCell(item.perempuan.toString(), 1f)
                        DataCell(item.jumlah.toString(), 1f)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Total Section
                val totalLaki = dataPenduduk.sumOf { it.lakiLaki }
                val totalPerempuan = dataPenduduk.sumOf { it.perempuan }
                val total = totalLaki + totalPerempuan

                Divider(thickness = 1.dp, color = Color.Gray)
                Spacer(modifier = Modifier.height(12.dp))

                Text("Total Penduduk Tahun $selectedTahun", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text("👦 Laki-laki : $totalLaki", color = Color(0xFF1565C0))
                Text("👧 Perempuan : $totalPerempuan", color = Color(0xFFD81B60))
                Text("👥 Total : $total", fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Composable
fun RowScope.HeaderCell(text: String, weight: Float) {
    Text(
        text = text,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF3E2723),
        modifier = Modifier
            .weight(weight)
            .padding(horizontal = 4.dp)
    )
}

@Composable
fun RowScope.DataCell(text: String, weight: Float) {
    Text(
        text = text,
        fontSize = 14.sp,
        modifier = Modifier
            .weight(weight)
            .padding(horizontal = 4.dp)
    )
}

@Composable
fun TahunDropdown(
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
