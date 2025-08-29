package com.example.bps

// Imports Lengkap
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.ui.text.style.TextAlign

@Composable
fun IPMJatengScreen(navController: NavController) {
    val tahunList = listOf("2020", "2021", "2022", "2023", "2024")
    var selectedTahun by remember { mutableStateOf(tahunList[0]) }
    var expanded by remember { mutableStateOf(false) }

    // Data Dummy
    val dataIPM = listOf(
        listOf("Kab. Banjarnegara", "68.11", "7.91", "13.01", "9.25", "71.20"),
        listOf("Kab. Banyumas", "70.22", "8.33", "13.92", "10.17", "74.55"),
        listOf("Kab. Batang", "69.20", "8.01", "13.33", "9.50", "72.80"),
        listOf("Kab. Blora", "70.00", "8.11", "13.50", "9.75", "74.00"),
        listOf("Kab. Boyolali", "71.11", "8.22", "13.75", "10.00", "75.20"),
        listOf("Kab. Brebes", "68.33", "7.80", "12.90", "9.00", "70.90"),
        listOf("Kab. Cilacap", "69.44", "8.00", "13.20", "9.30", "73.00"),
        listOf("Kab. Demak", "68.95", "7.99", "13.15", "9.20", "72.00"),
        listOf("Kab. Grobogan", "68.77", "7.95", "13.05", "9.10", "71.70"),
        listOf("Kab. Jepara", "70.33", "8.10", "13.55", "9.80", "74.30"),
        listOf("Kab. Karanganyar", "71.90", "8.55", "14.05", "10.50", "76.10"),
        listOf("Kab. Kebumen", "69.01", "8.00", "13.30", "9.40", "73.10"),
        listOf("Kab. Kendal", "70.20", "8.15", "13.60", "9.90", "74.40"),
        listOf("Kab. Klaten", "70.80", "8.30", "13.85", "10.10", "75.00"),
        listOf("Kab. Kudus", "72.00", "8.60", "14.10", "10.60", "76.50"),
        listOf("Kab. Magelang", "70.60", "8.25", "13.70", "9.95", "74.70"),
        listOf("Kab. Pati", "69.90", "8.05", "13.45", "9.70", "73.80"),
        listOf("Kab. Pekalongan", "70.10", "8.10", "13.50", "9.85", "74.00"),
        listOf("Kab. Pemalang", "68.99", "8.00", "13.20", "9.30", "72.80"),
        listOf("Kab. Purbalingga", "69.11", "8.00", "13.25", "9.35", "73.00"),
        listOf("Kab. Purworejo", "70.30", "8.20", "13.65", "9.90", "74.20"),
        listOf("Kab. Rembang", "68.50", "7.95", "13.10", "9.15", "72.20"),
        listOf("Kab. Semarang", "71.40", "8.45", "13.90", "10.30", "75.50"),
        listOf("Kab. Sragen", "70.00", "8.15", "13.60", "9.85", "74.00"),
        listOf("Kab. Sukoharjo", "71.00", "8.35", "13.85", "10.00", "75.20"),
        listOf("Kab. Tegal", "69.20", "8.00", "13.30", "9.45", "73.10"),
        listOf("Kab. Temanggung", "70.00", "8.10", "13.50", "9.70", "74.00"),
        listOf("Kab. Wonogiri", "70.90", "8.30", "13.80", "9.95", "74.80"),
        listOf("Kab. Wonosobo", "69.70", "8.00", "13.40", "9.60", "73.50"),
        listOf("Kota Magelang", "74.50", "9.10", "15.00", "11.20", "78.00"),
        listOf("Kota Pekalongan", "74.10", "9.05", "14.90", "11.00", "77.80"),
        listOf("Kota Salatiga", "75.00", "9.20", "15.20", "11.40", "78.30"),
        listOf("Kota Semarang", "76.20", "9.40", "15.50", "11.80", "79.00"),
        listOf("Kota Surakarta", "75.50", "9.30", "15.30", "11.60", "78.60"),
        listOf("Kota Tegal", "74.00", "9.00", "14.80", "10.90", "77.50"),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8EF)) // warna krem batik
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Kembali",
                modifier = Modifier
                    .size(28.dp)
                    .clickable { navController.popBackStack() },
                tint = Color(0xFF6B3E26)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Indeks Pembangunan Manusia",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF6B3E26)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box {
            Text(
                text = "Tahun: $selectedTahun",
                modifier = Modifier
                    .background(Color(0xFFDDB892))
                    .clickable { expanded = true }
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                color = Color.White,
                fontSize = 16.sp
            )
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                tahunList.forEach { tahun ->
                    DropdownMenuItem(
                        text = { Text(tahun) },
                        onClick = {
                            selectedTahun = tahun
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("Kab/Kota", "UHH", "RLS", "HLS", "PPP", "IPM").forEach { header ->
                Text(
                    text = header,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f),
                    color = Color(0xFF6B3E26),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        dataIPM.forEach { row ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                row.forEach { item ->
                    Text(
                        text = item,
                        fontSize = 14.sp,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
