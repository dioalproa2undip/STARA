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

data class UMK(
    val daerah: String,
    val jumlah: Int
)

@Composable
fun UMKScreen(navController: NavController) {
    val tahunList = listOf("2020", "2021", "2022", "2023", "2024")
    var selectedTahun by remember { mutableStateOf("2024") }

    // Data dummy sama untuk semua tahun (bisa dipisah per tahun nanti)
    val data = listOf(
        UMK("Kab. Banjarnegara", 90000),
        UMK("Kab. Banyumas", 110000),
        UMK("Kab. Batang", 87000),
        UMK("Kab. Blora", 95000),
        UMK("Kab. Boyolali", 98000),
        UMK("Kab. Brebes", 105000),
        UMK("Kab. Cilacap", 115000),
        UMK("Kab. Demak", 97000),
        UMK("Kab. Grobogan", 103000),
        UMK("Kab. Jepara", 102000),
        UMK("Kab. Karanganyar", 94000),
        UMK("Kab. Kebumen", 93000),
        UMK("Kab. Kendal", 99000),
        UMK("Kab. Klaten", 97000),
        UMK("Kab. Kudus", 101000),
        UMK("Kab. Magelang", 96000),
        UMK("Kab. Pati", 97000),
        UMK("Kab. Pekalongan", 95000),
        UMK("Kab. Pemalang", 94000),
        UMK("Kab. Purbalingga", 92000),
        UMK("Kab. Purworejo", 91000),
        UMK("Kab. Rembang", 89000),
        UMK("Kab. Semarang", 98000),
        UMK("Kab. Sragen", 95000),
        UMK("Kab. Sukoharjo", 94000),
        UMK("Kab. Tegal", 96000),
        UMK("Kab. Temanggung", 93000),
        UMK("Kab. Wonogiri", 91000),
        UMK("Kab. Wonosobo", 92000),
        UMK("Kota Magelang", 70000),
        UMK("Kota Pekalongan", 72000),
        UMK("Kota Salatiga", 71000),
        UMK("Kota Semarang", 120000),
        UMK("Kota Surakarta", 110000),
        UMK("Kota Tegal", 95000)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Upah Minimum Kabupaten/Kota (UMK)\ndi Provinsi Jawa Tengah(rupiah) - $selectedTahun",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6B3E26)
        )

        Spacer(modifier = Modifier.height(16.dp))

        TahunDropdownehy(tahunList, selectedTahun) {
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
                    Text("Lap. jumlah", Modifier.weight(1f), fontWeight = FontWeight.Bold)

                }

                data.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(0.5.dp, Color.LightGray)
                            .padding(vertical = 6.dp)
                    ) {
                        Text(item.daerah, Modifier.weight(1f))
                        Text("${item.jumlah}", Modifier.weight(1f))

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
fun TahunDropdownehy(tahunList: List<String>, selected: String, onSelected: (String) -> Unit) {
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
