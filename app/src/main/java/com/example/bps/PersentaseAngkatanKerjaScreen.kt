package com.example.bps

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class PendudukYangBekerjaData(
    val sd: Triple<Int, Int, Int>,
    val smp: Triple<Int, Int, Int>,
    val sma: Triple<Int, Int, Int>,
    val sarjana: Triple<Int, Int, Int>,
    val pasca: Triple<Int, Int, Int>
)

@Composable
fun PersentaseAngkatanKerjaScreen(navController: NavController) {
    val tahunList = listOf("2020", "2021", "2022", "2023", "2024")
    var selectedTahun by remember { mutableStateOf("2024") }

    val dataPerTahun = mapOf(
        "2020" to PendudukYangBekerjaData(Triple(300, 250, 550), Triple(50, 60, 110), Triple(100, 120, 220), Triple(100, 100, 200), Triple(200, 200, 400)),
        "2021" to PendudukYangBekerjaData(Triple(300, 250, 550), Triple(50, 60, 110), Triple(100, 120, 220), Triple(100, 100, 200), Triple(200, 200, 400)),
        "2022" to PendudukYangBekerjaData(Triple(300, 250, 550), Triple(50, 60, 110), Triple(100, 120, 220), Triple(100, 100, 200), Triple(200, 200, 400)),
        "2023" to PendudukYangBekerjaData(Triple(300, 250, 550), Triple(50, 60, 110), Triple(100, 120, 220), Triple(100, 100, 200), Triple(200, 200, 400)),
        "2024" to PendudukYangBekerjaData(Triple(300, 250, 550), Triple(50, 60, 110), Triple(100, 120, 220), Triple(100, 100, 200), Triple(200, 200, 400))
    )

    val data = dataPerTahun[selectedTahun]!!

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Persentase Penduduk yang Bekerja\nmenurut Tingkat Pendidikan dan Jenis Kelamin - $selectedTahun",
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF6B3E26)
        )

        Spacer(modifier = Modifier.height(12.dp))

        TahunDrop(tahunList, selectedTahun) { selectedTahun = it }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8F2)),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                EducationTableHeader()
                EducationDataRow("SD ke Bawah", data.sd)
                EducationDataRow("SMP", data.smp)
                EducationDataRow("SMA", data.sma)
                EducationDataRow("Sarjana", data.sarjana)
                EducationDataRow("PascaSarjana", data.pasca)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B3E26)),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Default.ArrowBack, contentDescription = "kembali", tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Kembali", color = Color.White)
        }
    }
}

@Composable
fun TahunDrop(tahunList: List<String>, selected: String, onSelected: (String) -> Unit) {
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
fun EducationTableHeader() {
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
fun EducationDataRow(label: String, data: Triple<Int, Int, Int>) {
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
fun IndicatorRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .border(1.dp, Color(0xFFD7CCC8), RoundedCornerShape(8.dp))
            .padding(8.dp)
    ) {
        Text(label, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
        Text(value, fontWeight = FontWeight.Bold)
    }
}
