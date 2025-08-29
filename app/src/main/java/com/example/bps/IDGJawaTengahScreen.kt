package com.example.bps

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// DATA CLASS
data class IDGEntry(
    val kabupaten: String,
    val pendapatan: Double,
    val profesional: Double,
    val parlemen: Double,
    val idg: Double
)

@Composable
fun IDGJawaTengahScreen(
    onBackClick: () -> Unit = {},
    onExportClick: () -> Unit = {}
) {
    val tahunList = (2020..2024).toList()
    var selectedYear by remember { mutableStateOf(2024) }
    var expanded by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    val idgData = listOf(
        IDGEntry("Kabupaten Banjarnegara", 34.5, 20.1, 16.3, 70.2),
        IDGEntry("Kabupaten Banyumas", 36.7, 21.4, 19.0, 72.5),
        IDGEntry("Kabupaten Batang", 31.9, 18.7, 14.8, 66.9),
        IDGEntry("Kabupaten Blora", 32.8, 19.2, 15.2, 67.5),
        IDGEntry("Kabupaten Boyolali", 35.2, 22.0, 18.0, 71.4),
        IDGEntry("Kabupaten Brebes", 30.5, 17.9, 13.2, 65.1),
        IDGEntry("Kabupaten Cilacap", 33.6, 20.4, 17.1, 69.3),
        IDGEntry("Kabupaten Demak", 32.4, 19.1, 14.9, 67.0),
        IDGEntry("Kabupaten Grobogan", 31.7, 18.5, 13.8, 66.2),
        IDGEntry("Kabupaten Jepara", 35.9, 22.3, 18.7, 71.9),
        IDGEntry("Kabupaten Karanganyar", 37.5, 23.5, 20.1, 73.8),
        IDGEntry("Kabupaten Kebumen", 33.2, 20.0, 16.8, 69.8),
        IDGEntry("Kabupaten Kendal", 34.0, 20.7, 17.5, 70.5),
        IDGEntry("Kabupaten Klaten", 35.6, 21.9, 18.4, 71.6),
        IDGEntry("Kabupaten Kudus", 38.1, 25.0, 21.3, 75.2),
        IDGEntry("Kabupaten Magelang", 36.0, 22.8, 19.5, 72.9),
        IDGEntry("Kabupaten Pati", 33.8, 20.2, 16.4, 69.7),
        IDGEntry("Kabupaten Pekalongan", 32.5, 19.3, 15.5, 67.6),
        IDGEntry("Kabupaten Pemalang", 31.8, 18.8, 14.2, 66.4),
        IDGEntry("Kabupaten Purbalingga", 34.7, 21.0, 17.3, 70.9),
        IDGEntry("Kabupaten Purworejo", 33.4, 20.1, 16.0, 69.0),
        IDGEntry("Kabupaten Rembang", 32.0, 18.9, 14.5, 66.7),
        IDGEntry("Kabupaten Semarang", 36.8, 23.0, 19.8, 73.2),
        IDGEntry("Kabupaten Sragen", 34.6, 21.2, 17.0, 70.6),
        IDGEntry("Kabupaten Sukoharjo", 35.1, 21.8, 17.9, 71.1),
        IDGEntry("Kabupaten Tegal", 32.9, 19.4, 15.7, 68.0),
        IDGEntry("Kabupaten Temanggung", 33.1, 19.7, 15.9, 68.7),
        IDGEntry("Kabupaten Wonogiri", 34.3, 20.6, 16.6, 70.1),
        IDGEntry("Kabupaten Wonosobo", 33.5, 20.3, 16.2, 69.4),
        IDGEntry("Kota Magelang", 39.2, 26.1, 22.5, 76.0),
        IDGEntry("Kota Pekalongan", 37.0, 24.2, 20.2, 74.0),
        IDGEntry("Kota Salatiga", 38.6, 25.4, 21.7, 75.7),
        IDGEntry("Kota Semarang", 42.3, 30.6, 26.5, 80.5),
        IDGEntry("Kota Surakarta", 41.0, 29.8, 25.3, 79.0),
        IDGEntry("Kota Tegal", 36.3, 23.8, 19.6, 73.0)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F0E1))
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {
        Text(
            text = "Indeks Pemberdayaan Gender (IDG)",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = Color(0xFF6A4028)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Box {
            OutlinedButton(
                onClick = { expanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Tahun: $selectedYear")
            }

            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                tahunList.forEach {
                    DropdownMenuItem(
                        text = { Text(it.toString()) },
                        onClick = {
                            selectedYear = it
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Header Tabel
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color(0xFFEEE0C9))
                .padding(8.dp)
        ) {
            Text("Kab/Kota", Modifier.weight(2f), fontWeight = FontWeight.Bold)
            Text("Pendapatan", Modifier.weight(1.5f), fontWeight = FontWeight.Bold)
            Text("Profesional", Modifier.weight(1.5f), fontWeight = FontWeight.Bold)
            Text("Parlemen", Modifier.weight(1.5f), fontWeight = FontWeight.Bold)
            Text("IDG", Modifier.weight(1f), fontWeight = FontWeight.Bold)
        }

        // Isi Tabel
        idgData.forEach { entry ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .border(0.5.dp, Color.LightGray)
                    .background(Color.White)
                    .padding(vertical = 4.dp)
            ) {
                Text(entry.kabupaten, Modifier.weight(2f).padding(4.dp))
                Text("${entry.pendapatan}%", Modifier.weight(1.5f).padding(4.dp))
                Text("${entry.profesional}%", Modifier.weight(1.5f).padding(4.dp))
                Text("${entry.parlemen}%", Modifier.weight(1.5f).padding(4.dp))
                Text("${entry.idg}", Modifier.weight(1f).padding(4.dp))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = onBackClick,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFAA5D3B))
            ) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Kembali")
            }

            Button(
                onClick = onExportClick,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB56B2B))
            ) {
                Icon(Icons.Default.FileDownload, contentDescription = "Export")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Export PDF")
            }
        }
    }
}
