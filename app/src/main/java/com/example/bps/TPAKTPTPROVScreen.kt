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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

data class TPTTPAK(
    val kabKota: String,
    val tahun: Int,
    val tpak: Double,
    val tpt: Double
)

val semuaKabupatenKota = listOf(
    "Kota Semarang", "Kota Surakarta", "Kota Salatiga", "Kota Magelang", "Kota Pekalongan", "Kota Tegal",
    "Kab. Semarang", "Kab. Demak", "Kab. Kendal", "Kab. Grobogan", "Kab. Blora", "Kab. Kudus", "Kab. Jepara",
    "Kab. Pati", "Kab. Rembang", "Kab. Boyolali", "Kab. Sragen", "Kab. Karanganyar", "Kab. Wonogiri",
    "Kab. Sukoharjo", "Kab. Klaten", "Kab. Magelang", "Kab. Temanggung", "Kab. Wonosobo", "Kab. Purworejo",
    "Kab. Kebumen", "Kab. Banjarnegara", "Kab. Purbalingga", "Kab. Banyumas", "Kab. Cilacap", "Kab. Batang",
    "Kab. Pekalongan", "Kab. Pemalang", "Kab. Tegal", "Kab. Brebes"
)

@Composable
fun TPAKTPTPROVScreen(
    onBackClick: () -> Unit = {},
    onExportClick: () -> Unit = {}
) {
    var selectedYear by remember { mutableStateOf(2024) }

    // Generate dummy data per tahun
    val data: List<TPTTPAK> = remember(selectedYear) {
        semuaKabupatenKota.map {
            TPTTPAK(
                kabKota = it,
                tahun = selectedYear,
                tpak = Random.nextDouble(60.0, 80.0),
                tpt = Random.nextDouble(2.0, 10.0)
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = onBackClick, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6A1B9A))) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Kembali", color = Color.White)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Tahun:", fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.width(8.dp))
                var expanded by remember { mutableStateOf(false) }
                Box {
                    Button(onClick = { expanded = true }) {
                        Text(selectedYear.toString())
                    }
                    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        (2020..2024).forEach {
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
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Data TPAK dan TPT Kabupaten/Kota di Jawa Tengah",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = Color(0xFF333333)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Header tabel
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE0E0E0))
                .padding(8.dp)
        ) {
            Text("Kab/Kota", modifier = Modifier.weight(2f), fontWeight = FontWeight.Bold)
            Text("TPAK (%)", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
            Text("TPT (%)", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
        }

        // Isi tabel
        data.forEach {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(0.5.dp, Color.LightGray)
                    .padding(8.dp)
            ) {
                Text(it.kabKota, modifier = Modifier.weight(2f), fontSize = 14.sp)
                Text(String.format("%.1f", it.tpak), modifier = Modifier.weight(1f), fontSize = 14.sp)
                Text(String.format("%.1f", it.tpt), modifier = Modifier.weight(1f), fontSize = 14.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onExportClick,
            modifier = Modifier.align(Alignment.End),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB71C1C))
        ) {
            Icon(Icons.Default.FileDownload, contentDescription = "Export PDF", tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Export PDF", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
