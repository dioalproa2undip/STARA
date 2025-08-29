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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import kotlin.math.roundToInt

data class AngkatanKerjaEntry(
    val tahun: Int,
    val tpak: Double,
    val tpt: Double
)

@Composable
fun TPAKTPTScreen(
    onBackClick: () -> Unit = {},
    onExportClick: () -> Unit = {}
) {
    val scrollState = rememberScrollState()

    val data = listOf(
        AngkatanKerjaEntry(2020, 68.4, 6.9),
        AngkatanKerjaEntry(2021, 69.2, 6.5),
        AngkatanKerjaEntry(2022, 70.1, 5.9),
        AngkatanKerjaEntry(2023, 70.8, 5.5),
        AngkatanKerjaEntry(2024, 71.4, 5.1)
    )

    val maxVal = maxOf(data.maxOf { it.tpak }, data.maxOf { it.tpt })

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F0E1))
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {
        Text(
            text = "Perkembangan TPAK & TPT",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = Color(0xFF6A4028)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Tabel Header
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color(0xFFEEE0C9))
                .padding(8.dp)
        ) {
            Text("Tahun", Modifier.weight(1f), fontWeight = FontWeight.Bold)
            Text("TPAK (%)", Modifier.weight(1f), fontWeight = FontWeight.Bold)
            Text("TPT (%)", Modifier.weight(1f), fontWeight = FontWeight.Bold)
        }

        // Tabel Isi
        data.forEach {
            Row(
                Modifier
                    .fillMaxWidth()
                    .border(0.5.dp, Color.Gray)
                    .background(Color.White)
                    .padding(8.dp)
            ) {
                Text("${it.tahun}", Modifier.weight(1f), fontSize = 16.sp)
                Text("${it.tpak}", Modifier.weight(1f), fontSize = 16.sp)
                Text("${it.tpt}", Modifier.weight(1f), fontSize = 16.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            "Visualisasi Bar Chart",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = Color(0xFF6A4028)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Bar Chart
        Column {
            data.forEach { entry ->
                Text("Tahun ${entry.tahun}", fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(bottom = 4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .height(24.dp)
                            .width((entry.tpak / maxVal * 250).dp)
                            .background(Color(0xFF1E88E5))
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("TPAK: ${entry.tpak.roundToInt()}%", fontSize = 14.sp)
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .height(24.dp)
                            .width((entry.tpt / maxVal * 250).dp)
                            .background(Color(0xFFD32F2F))
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("TPT: ${entry.tpt.roundToInt()}%", fontSize = 14.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Tombol Aksi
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
                Icon(Icons.Default.FileDownload, contentDescription = "Export PDF")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Export PDF")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}
