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

data class GajiBersih (
    val daerah : String,
    val formal : Int,
    val informal : Int
)
@Composable
fun GajiBersihScreen(navController: NavController){
    val tahunList = listOf("2020", "2021", "2022", "2023", "2024")
    var selectedTahun by remember { mutableStateOf("2024") }

    val data = listOf(
        GajiBersih("Kab. Banyumas", 110000, 85000),
        GajiBersih("Kab. Batang", 87000, 72000),
        GajiBersih("Kab. Blora", 95000, 73000),
        GajiBersih("Kab. Boyolali", 98000, 76000),
        GajiBersih("Kab. Brebes", 105000, 82000),
        GajiBersih("Kab. Cilacap", 115000, 88000),
        GajiBersih("Kab. Demak", 97000, 74000),
        GajiBersih("Kab. Grobogan", 103000, 81000),
        GajiBersih("Kab. Jepara", 102000, 80000),
        GajiBersih("Kab. Karanganyar", 94000, 71000),
        GajiBersih("Kab. Kebumen", 93000, 70000),
        GajiBersih("Kab. Kendal", 99000, 78000),
        GajiBersih("Kab. Klaten", 97000, 75000),
        GajiBersih("Kab. Kudus", 101000, 82000),
        GajiBersih("Kab. Magelang", 96000, 73000),
        GajiBersih("Kab. Pati", 97000, 74000),
        GajiBersih("Kab. Pekalongan", 95000, 72000),
        GajiBersih("Kab. Pemalang", 94000, 71000),
        GajiBersih("Kab. Purbalingga", 92000, 70000),
        GajiBersih("Kab. Purworejo", 91000, 69000),
        GajiBersih("Kab. Rembang", 89000, 68000),
        GajiBersih("Kab. Semarang", 98000, 75000),
        GajiBersih("Kab. Sragen", 95000, 72000),
        GajiBersih("Kab. Sukoharjo", 94000, 71000),
        GajiBersih("Kab. Tegal", 96000, 73000),
        GajiBersih("Kab. Temanggung", 93000, 70000),
        GajiBersih("Kab. Wonogiri", 91000, 69000),
        GajiBersih("Kab. Wonosobo", 92000, 70000),
        GajiBersih("Kota Magelang", 70000, 50000),
        GajiBersih("Kota Pekalongan", 72000, 51000),
        GajiBersih("Kota Salatiga", 71000, 52000),
        GajiBersih("Kota Semarang", 120000, 90000),
        GajiBersih("Kota Surakarta", 110000, 85000),
        GajiBersih("Kota Tegal", 95000, 78000)
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ){
        Text(
            text = "Rata-Rata Upah/Gaji Bersih Sebulan Pekerja Forman dan Informal Menurut KabupatenKota di Provinsi Jawa Tengah ",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6B3E26)
        )
        Spacer(modifier = Modifier.height(16.dp))

        TahunDropdownekf(tahunList, selectedTahun){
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
                    Text("Lap. formal", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                    Text("Lap. informal", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                }

                data.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(0.5.dp, Color.LightGray)
                            .padding(vertical = 6.dp)
                    ) {
                        Text(item.daerah, Modifier.weight(1f))
                        Text("${item.formal}", Modifier.weight(1f))
                        Text("${item.informal}", Modifier.weight(1f))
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
fun TahunDropdownekf(tahunList: List<String>, selected: String, onSelected: (String) -> Unit) {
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
