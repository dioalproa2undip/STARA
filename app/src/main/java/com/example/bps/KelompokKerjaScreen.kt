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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.max

data class KelompokUsiaData(
    val kelompok: String,
    val lakiLaki: Int,
    val perempuan: Int
)

enum class BuruhBarDirection { LEFT, RIGHT }

@Composable
fun KelompokKerjaScreen() {
    val years = (2020..2024).toList()
    var selectedYear by remember { mutableIntStateOf(2024) }

    val dataPerYear = mapOf(
        2020 to generateKelompokUsiaData(),
        2021 to generateKelompokUsiaData(),
        2022 to generateKelompokUsiaData(),
        2023 to generateKelompokUsiaData(),
        2024 to generateKelompokUsiaData()
    )

    val kelompokList = dataPerYear[selectedYear] ?: emptyList()
    val maxValue = kelompokList.maxOf { max(it.lakiLaki, it.perempuan) }.toFloat()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F4F8))
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "📊 Penduduk Bekerja Berdasarkan Kelompok Umur",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        TahunSelectorDropdown(years, selectedYear) { selectedYear = it }
        Spacer(modifier = Modifier.height(16.dp))

        kelompokList.forEach { item ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(2.dp, RoundedCornerShape(12.dp))
                    .background(Color.White, shape = RoundedCornerShape(12.dp))
                    .padding(12.dp)
                    .padding(bottom = 8.dp)
                    .border(1.dp, Color(0xFFB0BEC5), RoundedCornerShape(12.dp))
                    .padding(4.dp)
            ) {
                Text(
                    text = "👥 Usia ${item.kelompok}",
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BarPendudukKerja(item.lakiLaki, maxValue, Color(0xFF1565C0), BuruhBarDirection.LEFT)
                    Spacer(modifier = Modifier.width(8.dp))
                    BarPendudukKerja(item.perempuan, maxValue, Color(0xFFD81B60), BuruhBarDirection.RIGHT)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "📌 Keterangan Kelompok Usia",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ShopeeStyleCard("15–24", "🧒", "Usia muda / pekerja baru")
            ShopeeStyleCard("25–54", "🧑‍💼", "Angkatan kerja utama")
            ShopeeStyleCard("55+", "👴", "Menjelang pensiun")
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun ShopeeStyleCard(label: String, emoji: String, desc: String) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(100.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "$emoji Usia $label", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(text = desc, fontSize = 12.sp, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun BarPendudukKerja(value: Int, maxValue: Float, color: Color, direction: BuruhBarDirection) {
    val fullWidth = 140.dp
    val barWidth = (value / maxValue).coerceAtMost(1f) * fullWidth.value

    Box(
        modifier = Modifier
            .width(fullWidth)
            .height(24.dp),
        contentAlignment = if (direction == BuruhBarDirection.LEFT) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .width(barWidth.dp)
                .fillMaxHeight()
                .background(color, shape = RoundedCornerShape(6.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "$value",
                fontSize = 10.sp,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }
    }
}

@Composable
fun TahunSelectorDropdown(years: List<Int>, selected: Int, onYearSelected: (Int) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier
                .shadow(2.dp, RoundedCornerShape(8.dp))
        ) {
            Text("Tahun: $selected")
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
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

fun generateKelompokUsiaData(): List<KelompokUsiaData> {
    return listOf(
        KelompokUsiaData("15–24", 124000, 90300),
        KelompokUsiaData("25–54", 430000, 398000),
        KelompokUsiaData("55+", 89000, 76999)
    )
}
