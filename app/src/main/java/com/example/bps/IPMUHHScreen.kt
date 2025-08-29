package com.example.bps

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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

data class IPMData(
    val kabupatenKota: String,
    val ihh: Int,
    val rls: Int,
    val hls: Int,
    val ppp: Int,
    val ipm: Int
)

@Composable
fun IPMUHHScreen(navController: NavController) {
    var selectedYear by remember { mutableStateOf(2020) }
    val years = (2020..2024).toList()

    val dataPerTahun = remember {
        mapOf(
            2020 to sampleData2020,
            2021 to sampleData2021,
            2022 to sampleData2022,
            2023 to sampleData2023,
            2024 to sampleData2024,
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF3E0)) // krem muda
            .padding(16.dp)
    ) {
        Text(
            "Tabel IPM Kabupaten/Kota Jawa Tengah",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6B4226) // coklat kayu
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Pilih Tahun:", fontSize = 16.sp, color = Color(0xFF4E342E))
            Spacer(modifier = Modifier.width(8.dp))
            DropdownMenuTahun(selectedYear, years) {
                selectedYear = it
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        val data = dataPerTahun[selectedYear] ?: emptyList()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .horizontalScroll(rememberScrollState())
                .padding(top = 8.dp)
        ) {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                HeaderRowJawa()
                data.forEach {
                    DataRowJawa(it)
                }
            }
        }
    }
}

@Composable
fun HeaderRowJawa() {
    Row(
        modifier = Modifier
            .background(Color(0xFF8D6E63)) // coklat gelap
            .padding(vertical = 8.dp)
    ) {
        TableCellJawa("Kab/Kota", true)
        TableCellJawa("IHH", true)
        TableCellJawa("RLS", true)
        TableCellJawa("HLS", true)
        TableCellJawa("PPP", true)
        TableCellJawa("IPM", true)
    }
}

@Composable
fun DataRowJawa(data: IPMData) {
    Row(
        modifier = Modifier
            .background(Color(0xFFFBE9E7)) // krem batik
    ) {
        TableCellJawa(data.kabupatenKota)
        TableCellJawa(data.ihh.toString())
        TableCellJawa(data.rls.toString())
        TableCellJawa(data.hls.toString())
        TableCellJawa(data.ppp.toString())
        TableCellJawa(data.ipm.toString())
    }
}

@Composable
fun TableCellJawa(text: String, isHeader: Boolean = false) {
    val backgroundColor = if (isHeader) Color(0xFF8D6E63) else Color.Transparent
    val textColor = if (isHeader) Color.White else Color(0xFF4E342E)

    Text(
        text = text,
        fontSize = if (isHeader) 14.sp else 13.sp,
        fontWeight = if (isHeader) FontWeight.Bold else FontWeight.Normal,
        color = textColor,
        modifier = Modifier
            .border(1.dp, Color(0xFFBCAAA4))
            .padding(8.dp)
            .width(120.dp)
            .background(backgroundColor)
    )
}

@Composable
fun DropdownMenuTahun(
    selectedYear: Int,
    years: List<Int>,
    onYearSelected: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        Button(
            onClick = { expanded = true },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6D4C41), // coklat tua
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(text = selectedYear.toString())
        }

        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            years.forEach { year ->
                DropdownMenuItem(
                    text = { Text(year.toString()) },
                    onClick = {
                        onYearSelected(year)
                        expanded = false
                    }
                )
            }
        }
    }
}

// Data Dummy IPM Kab/Kota se-Jawa Tengah
val kabupatenKotaJateng = listOf(
    "Kab. Banjarnegara", "Kab. Banyumas", "Kab. Batang", "Kab. Blora", "Kab. Boyolali",
    "Kab. Brebes", "Kab. Cilacap", "Kab. Demak", "Kab. Grobogan", "Kab. Jepara",
    "Kab. Karanganyar", "Kab. Kebumen", "Kab. Kendal", "Kab. Klaten", "Kab. Kudus",
    "Kab. Magelang", "Kab. Pati", "Kab. Pekalongan", "Kab. Pemalang", "Kab. Purbalingga",
    "Kab. Purworejo", "Kab. Rembang", "Kab. Semarang", "Kab. Sragen", "Kab. Sukoharjo",
    "Kab. Tegal", "Kab. Temanggung", "Kab. Wonogiri", "Kab. Wonosobo",
    "Kota Magelang", "Kota Pekalongan", "Kota Salatiga", "Kota Semarang",
    "Kota Surakarta", "Kota Tegal"
)

fun generateSampleData(yearOffset: Int = 0): List<IPMData> {
    return kabupatenKotaJateng.mapIndexed { index, name ->
        IPMData(
            kabupatenKota = name,
            ihh = 70 + (index % 5),
            rls = 8 + (index % 3),
            hls = 12 + (index % 4),
            ppp = 10000 + (index * 100),
            ipm = 65 + ((index % 10) + yearOffset)
        )
    }
}

val sampleData2020 = generateSampleData(0)
val sampleData2021 = generateSampleData(1)
val sampleData2022 = generateSampleData(2)
val sampleData2023 = generateSampleData(3)
val sampleData2024 = generateSampleData(4)
