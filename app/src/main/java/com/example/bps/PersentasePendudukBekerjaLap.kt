package com.example.bps

import androidx.compose.foundation.background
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

data class PersentasePenduduk(
    val sekolah: List<Triple<String, Int, Int>>, // (Umur, Laki, Perempuan)
)

@Composable
fun PersentasePendudukBekerjaJaLap(navController: NavController) {
    val tahunList = listOf("2020", "2021", "2022", "2023", "2024")
    var selectedTahun by remember { mutableStateOf("2024") }

    val dataPerTahun = mapOf(
        "2020" to PersentasePenduduk (listOf(Triple("Pertanian", 300, 250), Triple("Industri", 500, 480), Triple("Jasa/Lainnya", 150, 120))),
        "2021" to PersentasePenduduk(listOf(Triple("Pertanian", 310, 260), Triple("Industri", 510, 490), Triple("Jasa/Lainnya", 160, 130))),
        "2022" to PersentasePenduduk(listOf(Triple("Pertanian", 320, 270), Triple("Industri", 520, 500), Triple("Jasa/Lainnya", 170, 140))),
        "2023" to PersentasePenduduk(listOf(Triple("Pertanian", 330, 280), Triple("Industri", 530, 510), Triple("Jasa/Lainnya", 180, 150))),
        "2024" to PersentasePenduduk(listOf(Triple("Pertanian", 340, 290), Triple("Industri", 540, 520), Triple("Jasa/Lainnya+", 190, 160))),
    )

    val data = dataPerTahun[selectedTahun] ?: return

    // Hitung total akhir
    val totalLaki = data.sekolah.sumOf { it.second }
    val totalPerempuan = data.sekolah.sumOf { it.third }
    val totalSemua = totalLaki + totalPerempuan

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Persentase Penduduk yang Bekerja Menurut Lap.Pekerjaan - $selectedTahun",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6B3E26)
        )

        Spacer(modifier = Modifier.height(16.dp))

        TahunDropdownnempatt (tahunList, selectedTahun) {
            selectedTahun = it
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(4.dp, RoundedCornerShape(16.dp)),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8F2))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFD7CCC8))
                        .padding(vertical = 8.dp)
                ) {
                    Text("Lapangan Pekerjaan Utama", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                    Text("Laki-laki", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                    Text("Perempuan", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                    Text("Total", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                }

                data.sekolah.forEach {
                    val total = it.second + it.third
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) {
                        Text(it.first, Modifier.weight(1f))
                        Text("${it.second}", Modifier.weight(1f))
                        Text("${it.third}", Modifier.weight(1f))
                        Text("$total", Modifier.weight(1f))
                    }
                }

                Divider(color = Color.Gray, thickness = 1.dp, modifier = Modifier.padding(vertical = 8.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("total", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text("$totalLaki", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text("$totalPerempuan", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text("$totalSemua", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B3E26)),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Kembali ", color = Color.White)
        }
    }
}


@Composable
fun TahunDropdownnempatt(tahunList: List<String>, selected: String, onSelected: (String) -> Unit) {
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
