package com.example.bps

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun KemiskinanProvinsiScreen(navController: NavController) {
    val tahunList = listOf("2020", "2021", "2022", "2023", "2024")
    var selectedTahun by remember { mutableStateOf("2022") }

    val dataKemiskinan = mapOf(
        "2020" to KemiskinanData1(117.0, 8.2, 1.9, 0.7, 455.2),
        "2021" to KemiskinanData1(119.5, 7.9, 1.8, 0.6, 460.1),
        "2022" to KemiskinanData1(200.3, 7.2, 1.6, 0.5, 470.5),
        "2023" to KemiskinanData1(102.8, 6.8, 1.4, 0.4, 480.0),
        "2024" to KemiskinanData1(100.0, 6.5, 1.3, 0.3, 490.3),
    )

    val data = dataKemiskinan[selectedTahun]!!

    val faktorKetimpangan = listOf(
        Triple("Jumlah Penduduk Miskin (ribu)", data.jumlahPenduduk.toFloat(), "${data.jumlahPenduduk} ribu jiwa"),
        Triple("Persentase Penduduk Miskin (P0)", data.p0.toFloat(), "${data.p0}% dari total penduduk"),
        Triple("Indeks Kedalaman Kemiskinan (P1)", data.p1.toFloat(), "Semakin tinggi nilai P1, semakin dalam kemiskinan."),
        Triple("Indeks Keparahan Kemiskinan (P2)", data.p2.toFloat(), "Menunjukkan ketimpangan antar penduduk miskin."),
        Triple("Garis Kemiskinan (ribu rupiah)", data.garisKemiskinan.toFloat(), "Pendapatan minimum: Rp ${data.garisKemiskinan} ribu/bulan")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Perkembangan Kemiskinan di Kota Semarang",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0033A0),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Dropdown filter tahun
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Pilih Tahun:", fontSize = 16.sp)
            Spacer(modifier = Modifier.width(12.dp))

            var expanded by remember { mutableStateOf(false) }

            Box {
                OutlinedButton(onClick = { expanded = true }) {
                    Text(selectedTahun)
                }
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
        }

        // Kartu utama persentase kemiskinan
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.BarChart,
                    contentDescription = "Ikon Statistik",
                    tint = Color(0xFFFF9800),
                    modifier = Modifier.size(40.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = "Persentase Kemiskinan",
                        fontSize = 16.sp,
                        color = Color(0xFF0033A0)
                    )
                    Text(
                        text = "${data.p0}%",
                        fontSize = 24.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Kartu faktor ketimpangan tenaga kerja
        faktorKetimpangan.forEach { (judul, nilai, deskripsi) ->
            TenagaKotaCardd1(judul = judul, nilai = nilai, deskripsi = deskripsi)
            Spacer(modifier = Modifier.height(16.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))

        BackButtonTenagaKotaa1(navController)
    }
}

@Composable
fun TenagaKotaCardd1(judul: String, nilai: Float, deskripsi: String) {
    val barColor = when (judul) {
        "Persentase Penduduk Miskin (P0)" -> Color(0xFF42A5F5)
        "Indeks Kedalaman Kemiskinan (P1)" -> Color(0xFFFFB74D)
        "Indeks Keparahan Kemiskinan (P2)" -> Color(0xFFEF5350)
        else -> Color(0xFF66BB6A)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(14.dp)),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(15.dp)) {
            Text(
                text = judul,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF222222)
            )

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = (nilai / 10f).coerceIn(0f..1f),
                color = barColor,
                trackColor = Color.LightGray,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(50))
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = deskripsi,
                fontSize = 14.sp,
                color = Color.DarkGray
            )
        }
    }
}

@Composable
fun BackButtonTenagaKotaa1(navController: NavController) {
    Button(
        onClick = { navController.popBackStack() },
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0033A0)),
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        shape = RoundedCornerShape(10.dp)
    ) {
        Icon(
            imageVector = Icons.Default.ArrowBack,
            contentDescription = "Kembali",
            tint = Color.White
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "Kembali ke Menu Utama",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

data class KemiskinanData1(
    val jumlahPenduduk: Double,
    val p0: Double,
    val p1: Double,
    val p2: Double,
    val garisKemiskinan: Double
)
