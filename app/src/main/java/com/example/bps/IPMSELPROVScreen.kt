package com.example.bps

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class IPGData(
    val kabupaten: String,
    val ipg2020: Double,
    val ipg2021: Double,
    val ipg2022: Double,
    val ipg2023: Double,
    val ipg2024: Double,
)

@Composable
fun IPMSELPROVScreen(navController: NavController) {
    val dataIPG = listOf(
        IPGData("Kab. Banjarnegara", 91.2, 91.5, 91.7, 91.9, 92.1),
        IPGData("Kab. Banyumas", 90.1, 90.4, 90.6, 90.9, 91.2),
        IPGData("Kab. Batang", 89.9, 90.1, 90.3, 90.6, 90.8),
        IPGData("Kab. Blora", 88.8, 89.2, 89.5, 89.9, 90.2),
        IPGData("Kab. Boyolali", 91.5, 91.8, 92.1, 92.3, 92.6),
        IPGData("Kab. Brebes", 88.2, 88.5, 88.8, 89.0, 89.3),
        IPGData("Kab. Cilacap", 90.6, 90.9, 91.2, 91.5, 91.8),
        IPGData("Kab. Demak", 89.0, 89.4, 89.7, 90.0, 90.3),
        IPGData("Kab. Grobogan", 88.7, 89.0, 89.3, 89.6, 89.9),
        IPGData("Kab. Jepara", 90.2, 90.5, 90.8, 91.1, 91.4),
        IPGData("Kab. Karanganyar", 91.8, 92.1, 92.4, 92.6, 92.9),
        IPGData("Kab. Kebumen", 89.5, 89.8, 90.1, 90.3, 90.6),
        IPGData("Kab. Kendal", 89.9, 90.2, 90.5, 90.7, 91.0),
        IPGData("Kab. Klaten", 90.7, 91.0, 91.3, 91.6, 91.9),
        IPGData("Kab. Kudus", 91.2, 91.5, 91.8, 92.1, 92.3),
        IPGData("Kab. Magelang", 89.3, 89.6, 89.9, 90.1, 90.4),
        IPGData("Kab. Pati", 89.6, 89.9, 90.2, 90.5, 90.8),
        IPGData("Kab. Pekalongan", 90.1, 90.3, 90.6, 90.9, 91.2),
        IPGData("Kab. Pemalang", 88.9, 89.2, 89.5, 89.8, 90.1),
        IPGData("Kab. Purbalingga", 89.8, 90.1, 90.4, 90.7, 91.0),
        IPGData("Kab. Purworejo", 90.4, 90.7, 91.0, 91.3, 91.6),
        IPGData("Kab. Rembang", 88.5, 88.8, 89.1, 89.3, 89.6),
        IPGData("Kab. Semarang", 91.6, 91.9, 92.2, 92.5, 92.8),
        IPGData("Kab. Sragen", 90.2, 90.5, 90.8, 91.1, 91.4),
        IPGData("Kab. Sukoharjo", 91.1, 91.4, 91.7, 92.0, 92.3),
        IPGData("Kab. Tegal", 89.1, 89.4, 89.7, 90.0, 90.3),
        IPGData("Kab. Temanggung", 90.3, 90.6, 90.9, 91.2, 91.5),
        IPGData("Kab. Wonogiri", 89.7, 90.0, 90.3, 90.6, 90.9),
        IPGData("Kab. Wonosobo", 89.4, 89.7, 90.0, 90.3, 90.6),
        IPGData("Kota Magelang", 92.3, 92.6, 92.9, 93.1, 93.4),
        IPGData("Kota Pekalongan", 91.9, 92.2, 92.5, 92.8, 93.1),
        IPGData("Kota Salatiga", 92.6, 92.9, 93.2, 93.5, 93.8),
        IPGData("Kota Semarang", 93.0, 93.3, 93.6, 93.9, 94.2),
        IPGData("Kota Surakarta", 93.1, 93.4, 93.7, 94.0, 94.3),
        IPGData("Kota Tegal", 91.5, 91.8, 92.1, 92.4, 92.7),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
            }
            Text(
                text = "Indeks Pembangunan Gender (IPG) Kab/Kota di Jawa Tengah, 2020–2024",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF6B3E26),
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        TableHeaderr()

        dataIPG.forEach { ipg ->
            TableRow(ipg)
        }
    }
}

@Composable
fun TableHeaderr() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.Black)
            .padding(8.dp)
    ) {
        Text("Kab/Kota", fontWeight = FontWeight.Bold, modifier = Modifier.weight(2f))
        Text("2020", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        Text("2021", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        Text("2022", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        Text("2023", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        Text("2024", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
    }
}

@Composable
fun TableRow(data: IPGData) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(0.5.dp, Color.Gray)
            .padding(8.dp)
    ) {
        Text(data.kabupaten, modifier = Modifier.weight(2f))
        Text(String.format("%.1f", data.ipg2020), modifier = Modifier.weight(1f))
        Text(String.format("%.1f", data.ipg2021), modifier = Modifier.weight(1f))
        Text(String.format("%.1f", data.ipg2022), modifier = Modifier.weight(1f))
        Text(String.format("%.1f", data.ipg2023), modifier = Modifier.weight(1f))
        Text(String.format("%.1f", data.ipg2024), modifier = Modifier.weight(1f))
    }
}
