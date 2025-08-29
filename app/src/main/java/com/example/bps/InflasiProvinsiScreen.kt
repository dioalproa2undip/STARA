package com.example.bps

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class PendudukUsiaKerjaData(
    val bekerja: Triple<Int, Int, Int>,
    val pengangguran: Triple<Int, Int, Int>,
    val sekolah: Triple<Int, Int, Int>,
    val rumahTangga: Triple<Int, Int, Int>,
    val lainnya: Triple<Int, Int, Int>,
    val tpak: Double,
    val tkk: Double,
    val tpt: Double
)

@Composable
fun InflasiProvinsiScreen(navController: NavController) {
    val tahunList = listOf("2020", "2021", "2022", "2023", "2024")
    var selectedTahun by remember { mutableStateOf("2024") }

    val dataPerTahun = mapOf(
        "2020" to PendudukUsiaKerjaData(Triple(300, 250, 550), Triple(50, 60, 110),
            Triple(100, 120, 220), Triple(80, 150, 230), Triple(50, 40, 90),
            69.2, 94.0, 6.2),
        "2021" to PendudukUsiaKerjaData(Triple(310, 260, 570), Triple(60, 70, 130),
            Triple(110, 130, 240), Triple(90, 160, 250), Triple(60, 50, 110),
            68.9, 93.2, 6.8),
        "2022" to PendudukUsiaKerjaData(Triple(320, 270, 590), Triple(55, 65, 120),
            Triple(115, 125, 240), Triple(85, 155, 240), Triple(55, 45, 100),
            70.0, 92.5, 5.5),
        "2023" to PendudukUsiaKerjaData(Triple(330, 280, 610), Triple(50, 60, 110),
            Triple(120, 130, 250), Triple(80, 150, 230), Triple(50, 40, 90),
            71.3, 92.1, 5.6),
        "2024" to PendudukUsiaKerjaData(Triple(340, 290, 630), Triple(45, 55, 100),
            Triple(125, 135, 260), Triple(75, 145, 220), Triple(45, 35, 80),
            72.0, 91.7, 5.7)
    )

    val data = dataPerTahun[selectedTahun]!!

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Penduduk Usia Kerja - $selectedTahun",
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF6B3E26) // warna batik
        )

        Spacer(modifier = Modifier.height(12.dp))

        TahunDropdown(tahunList, selectedTahun) { selectedTahun = it }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(4.dp, RoundedCornerShape(16.dp)),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8F2))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                TableHeader()
                TableRow("Bekerja", data.bekerja)
                TableRow("Pengangguran Terbuka", data.pengangguran)
                TableRow("Sekolah", data.sekolah)
                TableRow("Mengurus Rumah Tangga", data.rumahTangga)
                TableRow("Lainnya", data.lainnya)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "📊 Indikator Ketenagakerjaan",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6B3E26),
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(modifier = Modifier.height(8.dp))

        IndikatorRow("Tingkat Partisipasi Angkatan Kerja (TPAK)", "${data.tpak} %")
        IndikatorRow("Tingkat Kesempatan Kerja (TKK)", "${data.tkk} %")
        IndikatorRow("Tingkat Pengangguran Terbuka (TPT)", "${data.tpt} %")

        Spacer(modifier = Modifier.height(28.dp))

        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B3E26)),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Kembali", color = Color.White)
        }
    }
}

@Composable
fun TahunDropdown(tahunList: List<String>, selected: String, onSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { expanded = true }) {
            Text(text = "Tahun: $selected")
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            tahunList.forEach {
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = {
                        onSelected(it)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun TableHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("Kegiatan", fontWeight = FontWeight.Bold, modifier = Modifier.weight(2f))
        Text("L", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        Text("P", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        Text("Total", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
    }
    Divider(thickness = 1.dp, color = Color.Gray)
}

@Composable
fun TableRow(label: String, data: Triple<Int, Int, Int>) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, modifier = Modifier.weight(2f))
        Text("${data.first}", modifier = Modifier.weight(1f))
        Text("${data.second}", modifier = Modifier.weight(1f))
        Text("${data.third}", modifier = Modifier.weight(1f))
    }
}

@Composable
fun IndikatorRow(nama: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .border(1.dp, Color(0xFFD7CCC8), RoundedCornerShape(8.dp))
            .padding(8.dp)
    ) {
        Text(nama, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
        Text(value, fontWeight = FontWeight.Bold)
    }
}
