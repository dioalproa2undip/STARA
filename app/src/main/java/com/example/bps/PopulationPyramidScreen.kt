package com.example.bps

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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.math.max



@Composable
fun PopulationPyramidScreen() {
    val years = (2020..2024).toList()
    var selectedYear by remember { mutableIntStateOf(2024) }

    var PendudukUmur by remember { mutableStateOf<List<PendudukUmur>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Fetch data when year changes
    LaunchedEffect(selectedYear) {
        try {
            isLoading = true
            errorMessage = null
            val response = withContext(Dispatchers.IO) {
                val call = RetrofitClient.apiService.getPendudukUmur(selectedYear)
                call.execute().body() ?: emptyList()
            }

            PendudukUmur = response
        } catch (e: Exception) {
            errorMessage = e.message
        } finally {
            isLoading = false
        }
    }

    val maxValue = PendudukUmur.maxOfOrNull { max(it.lakiLaki, it.perempuan) }?.toFloat() ?: 1f
    val totallakiLaki = PendudukUmur.sumOf { it.lakiLaki }
    val totalperempuan = PendudukUmur.sumOf { it.perempuan }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Piramida Penduduk Kota Semarang",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Tahun: ", fontSize = 16.sp)
            Spacer(modifier = Modifier.width(8.dp))
            DropdownMenuTahun(
                years = years,
                selected = selectedYear,
                onYearSelected = { selectedYear = it }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            CircularProgressIndicator()
        } else if (errorMessage != null) {
            Text("Error: $errorMessage", color = Color.Red)
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Text("Laki-laki", color = Color(0xFF1565C0), fontWeight = FontWeight.Medium)
                Text("Kelompok Umur", fontWeight = FontWeight.Medium)
                Text("Perempuan", color = Color(0xFFD81B60), fontWeight = FontWeight.Medium)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                PendudukUmur.reversed().forEach { entry ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        BarHalf(
                            value = entry.lakiLaki,
                            maxValue = maxValue,
                            color = Color(0xFF1565C0),
                            direction = BarDirection.LEFT
                        )

                        Text(
                            entry.umur,
                            modifier = Modifier.width(60.dp),
                            fontSize = 12.sp,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )

                        BarHalf(
                            value = entry.perempuan,
                            maxValue = maxValue,
                            color = Color(0xFFD81B60),
                            direction = BarDirection.RIGHT
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Divider(thickness = 1.dp, color = Color.Gray)
            Spacer(modifier = Modifier.height(12.dp))

            // Total Section
            Text("Total Penduduk Tahun $selectedYear", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text("👦 Laki-laki : $totallakiLaki", color = Color(0xFF1565C0))
            Text("👧 Perempuan : $totalperempuan", color = Color(0xFFD81B60))
            Text("👥 Total : ${totallakiLaki + totalperempuan}", fontWeight = FontWeight.Medium)
        }
    }
}

enum class BarDirection { LEFT, RIGHT }

@Composable
fun BarHalf(value: Int, maxValue: Float, color: Color, direction: BarDirection) {
    val fullWidth = 140.dp
    val barWidth = (value / maxValue).coerceAtMost(1f) * fullWidth.value

    Box(
        modifier = Modifier
            .width(fullWidth)
            .height(20.dp),
        contentAlignment = if (direction == BarDirection.LEFT) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .width(barWidth.dp)
                .fillMaxHeight()
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "$value",
                fontSize = 11.sp,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 4.dp),
                maxLines = 1
            )
        }
    }
}

@Composable
fun DropdownMenuTahun(
    years: List<Int>,
    selected: Int,
    onYearSelected: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        Button(onClick = { expanded = true }) {
            Text(text = selected.toString())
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
