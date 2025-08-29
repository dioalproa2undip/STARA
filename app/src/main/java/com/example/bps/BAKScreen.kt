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
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class BAK(
    val daerah: String,
    val sekolah: Int,
    val UrusRumahTangga: Int
)

@Composable
fun BAKScreen(navController: NavController) {
    val tahunList = listOf("2020", "2021", "2022", "2023", "2024")
    var selectedTahun by remember { mutableStateOf("2024") }

    // Data dummy sama untuk semua tahun (bisa dipisah per tahun nanti)
    val data = listOf(
        BAK("Kab. Banjarnegara", 90000, 75000),
        BAK("Kab. Banyumas", 110000, 85000),
        BAK("Kab. Batang", 87000, 72000),
        BAK("Kab. Blora", 95000, 73000),
        BAK("Kab. Boyolali", 98000, 76000),
        BAK("Kab. Brebes", 105000, 82000),
        BAK("Kab. Cilacap", 115000, 88000),
        BAK("Kab. Demak", 97000, 74000),
        BAK("Kab. Grobogan", 103000, 81000),
        BAK("Kab. Jepara", 102000, 80000),
        BAK("Kab. Karanganyar", 94000, 71000),
        BAK("Kab. Kebumen", 93000, 70000),
        BAK("Kab. Kendal", 99000, 78000),
        BAK("Kab. Klaten", 97000, 75000),
        BAK("Kab. Kudus", 101000, 82000),
        BAK("Kab. Magelang", 96000, 73000),
        BAK("Kab. Pati", 97000, 74000),
        BAK("Kab. Pekalongan", 95000, 72000),
        BAK("Kab. Pemalang", 94000, 71000),
        BAK("Kab. Purbalingga", 92000, 70000),
        BAK("Kab. Purworejo", 91000, 69000),
        BAK("Kab. Rembang", 89000, 68000),
        BAK("Kab. Semarang", 98000, 75000),
        BAK("Kab. Sragen", 95000, 72000),
        BAK("Kab. Sukoharjo", 94000, 71000),
        BAK("Kab. Tegal", 96000, 73000),
        BAK("Kab. Temanggung", 93000, 70000),
        BAK("Kab. Wonogiri", 91000, 69000),
        BAK("Kab. Wonosobo", 92000, 70000),
        BAK("Kota Magelang", 70000, 50000),
        BAK("Kota Pekalongan", 72000, 51000),
        BAK("Kota Salatiga", 71000, 52000),
        BAK("Kota Semarang", 120000, 90000),
        BAK("Kota Surakarta", 110000, 85000),
        BAK("Kota Tegal", 95000, 78000)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Jumlah Penduduk Usia 15+ yang Bekerja\nMenurut Lapangan Usaha - $selectedTahun",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6B3E26)
        )

        Spacer(modifier = Modifier.height(16.dp))

        TahunDropdowneh(tahunList, selectedTahun) {
            selectedTahun = it
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(4.dp, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8F2))
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFD7CCC8))
                        .border(1.dp, Color.Gray)
                        .padding(8.dp)
                ) {
                    Text("Kab/Kota", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                    Text("Lap. sekolah", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                    Text("Lap. UrusRumahTangga", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                }

                data.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(0.5.dp, Color.LightGray)
                            .padding(vertical = 6.dp)
                    ) {
                        Text(item.daerah, Modifier.weight(1f))
                        Text("${item.sekolah}", Modifier.weight(1f))
                        Text("${item.UrusRumahTangga}", Modifier.weight(1f))
                    }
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
            Text("ꦩ꧀ꦧꦭꦶꦏ꧀ Menyang Menu Provinsi", color = Color.White)
        }
    }
}

@Composable
fun TahunDropdowneh(tahunList: List<String>, selected: String, onSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { expanded = true }) {
            Text("Tahun: $selected")
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            tahunList.forEach { tahun ->
                DropdownMenuItem(
                    text = { Text(tahun) },
                    onClick = {
                        onSelected(tahun)
                        expanded = false
                    }
                )
            }
        }
    }
}
