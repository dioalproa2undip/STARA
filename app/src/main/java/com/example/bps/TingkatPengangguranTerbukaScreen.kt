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
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class Pengangguran(
    val kelompokUmur: List<Triple<String, Int, Int>> // (Gender, Kota, Desa)
)

@Composable
fun TingkatPengangguranTerbukaScreen(navController: NavController) {
    val tahunList = listOf("2020", "2021", "2022", "2023", "2024")
    var selectedTahun by remember { mutableStateOf("2024") }

    val dataPerTahun = mapOf(
        "2020" to Pengangguran(
            listOf(
                Triple("Laki-Laki", 300, 250),
                Triple("Perempuan", 500, 480)
            )
        ),
        "2021" to Pengangguran(
            listOf(
                Triple("Laki-Laki", 310, 260),
                Triple("Perempuan", 510, 490)
            )
        ),
        "2022" to Pengangguran(
            listOf(
                Triple("Laki-Laki", 320, 270),
                Triple("Perempuan", 520, 500)
            )
        ),
        "2023" to Pengangguran(
            listOf(
                Triple("Laki-Laki", 330, 280),
                Triple("Perempuan", 530, 510)
            )
        ),
        "2024" to Pengangguran(
            listOf(
                Triple("Laki-Laki", 340, 290),
                Triple("Perempuan", 540, 520)
            )
        )
    )

    val data = dataPerTahun[selectedTahun] ?: return

    val totalLaki = data.kelompokUmur.firstOrNull { it.first == "Laki-Laki" }?.let { it.second + it.third } ?: 0
    val totalPerempuan = data.kelompokUmur.firstOrNull { it.first == "Perempuan" }?.let { it.second + it.third } ?: 0
    val totalSemua = totalLaki + totalPerempuan

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "ꦥꦼꦤ꧀ꦢꦸꦏꦸꦏꦺꦴꦠ ꦲꦸꦱꦶꦪꦏꦼꦫꦴ\nTingkat Pengangguran Terbuka - $selectedTahun",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6B3E26)
        )

        Spacer(modifier = Modifier.height(16.dp))

        TahunDropdownng(tahunList, selectedTahun) {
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
                    Text("Jenis Kelamin", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                    Text("Kota", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                    Text("Desa", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                    Text("Total", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                }

                data.kelompokUmur.forEach {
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
                        .padding(vertical = 6.dp)
                ) {
                    Text("ꦠꦺꦴꦠꦭ꧀", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text("-", modifier = Modifier.weight(1f)) // kosong karena sudah di-total
                    Text("-", modifier = Modifier.weight(1f))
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
            Icon(Icons.Default.ArrowBack, contentDescription = "Mbalik", tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("ꦩ꧀ꦧꦭꦶꦏ꧀ Menyang Menu Utama", color = Color.White)
        }
    }
}

@Composable
fun TahunDropdownng(tahunList: List<String>, selected: String, onSelected: (String) -> Unit) {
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
