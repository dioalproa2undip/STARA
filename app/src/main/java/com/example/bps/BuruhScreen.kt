package com.example.bps

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BuruhScreen() {
    val tahunTersedia = (2020..2024).toList()
    var tahunDipilih by remember { mutableStateOf(tahunTersedia.last()) }
    val dataUpah = generateDummyUpahBuruh(tahunDipilih)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDF7E4))
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Upah Buruh Jawa Tengah",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4E342E)
        )

        Spacer(modifier = Modifier.height(12.dp))

        UpahDropdown(tahunTersedia, tahunDipilih) { tahunDipilih = it }

        Spacer(modifier = Modifier.height(16.dp))

        // Header tabel
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFD7CCC8))
                .padding(vertical = 8.dp)
        ) {
            HeaderUpahCell("Kab/Kota", 1.5f)
            HeaderUpahCell("Laki-Laki", 1f)
            HeaderUpahCell("Perempuan", 1f)
            HeaderUpahCell("Total", 1f)
        }

        // Data baris
        dataUpah.forEach { item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(0.5.dp, Color.Gray)
                    .padding(vertical = 6.dp)
            ) {
                DataUpahCell(item.namaDaerah, 1.5f)
                DataUpahCell("Rp ${item.upahLaki}", 1f)
                DataUpahCell("Rp ${item.upahPerempuan}", 1f)
                DataUpahCell("Rp ${item.totalUpah}", 1f)
            }
        }
    }
}

@Composable
fun RowScope.HeaderUpahCell(text: String, weight: Float) {
    Text(
        text = text,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF3E2723),
        modifier = Modifier
            .weight(weight)
            .padding(horizontal = 4.dp)
    )
}

@Composable
fun RowScope.DataUpahCell(text: String, weight: Float) {
    Text(
        text = text,
        fontSize = 14.sp,
        modifier = Modifier
            .weight(weight)
            .padding(horizontal = 4.dp)
    )
}

@Composable
fun UpahDropdown(
    listTahun: List<Int>,
    tahunTerpilih: Int,
    onPilihTahun: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(
            onClick = { expanded = true },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color(0xFFEFEBE9)
            )
        ) {
            Text("Tahun: $tahunTerpilih", color = Color(0xFF4E342E))
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            listTahun.forEach { tahun ->
                DropdownMenuItem(
                    text = { Text(tahun.toString()) },
                    onClick = {
                        onPilihTahun(tahun)
                        expanded = false
                    }
                )
            }
        }
    }
}

// Data class untuk upah buruh
data class UpahBuruh(
    val namaDaerah: String,
    val upahLaki: Int,
    val upahPerempuan: Int,
    val totalUpah: Int
)

// Generate data dummy upah buruh untuk seluruh kab/kota Jateng
fun generateDummyUpahBuruh(tahun: Int): List<UpahBuruh> {
    val baseLaki = 2500000
    val basePerempuan = 2300000

    val kabKotaJateng = listOf(
        "Kabupaten Banjarnegara", "Kabupaten Banyumas", "Kabupaten Batang", "Kabupaten Blora",
        "Kabupaten Boyolali", "Kabupaten Brebes", "Kabupaten Cilacap", "Kabupaten Demak",
        "Kabupaten Grobogan", "Kabupaten Jepara", "Kabupaten Karanganyar", "Kabupaten Kebumen",
        "Kabupaten Kendal", "Kabupaten Klaten", "Kabupaten Kudus", "Kabupaten Magelang",
        "Kabupaten Pati", "Kabupaten Pekalongan", "Kabupaten Pemalang", "Kabupaten Purbalingga",
        "Kabupaten Purworejo", "Kabupaten Rembang", "Kabupaten Semarang", "Kabupaten Sragen",
        "Kabupaten Sukoharjo", "Kabupaten Tegal", "Kabupaten Temanggung", "Kabupaten Wonogiri",
        "Kabupaten Wonosobo", "Kota Magelang", "Kota Pekalongan", "Kota Salatiga",
        "Kota Semarang", "Kota Surakarta", "Kota Tegal"
    )

    return kabKotaJateng.mapIndexed { index, nama ->
        val upahL = baseLaki + (index * 1500) + (tahun - 2020) * 30000
        val upahP = basePerempuan + (index * 1400) + (tahun - 2020) * 28000
        UpahBuruh(
            namaDaerah = nama,
            upahLaki = upahL,
            upahPerempuan = upahP,
            totalUpah = upahL + upahP
        )
    }
}
