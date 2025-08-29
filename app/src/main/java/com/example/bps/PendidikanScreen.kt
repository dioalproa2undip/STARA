package com.example.bps

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.draw.clip
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun PendidikanScreen(navController: NavController) {
    val faktorKetimpangan = listOf(
        Triple("SD", 2.3f, "Pendidikan SD"),
        Triple("SMP", 0.43f, "Pendidikan SMP"),
        Triple("SMA", 3.42f, "Pendidikan SMA"),
        Triple("Sarjana", 0.32f, "Sarjana"),
        Triple("PascaSarjana", 3.33f, "PascaSarjana")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "🎓 Pendidikan\nKota Semarang",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0033A0),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Rata-rata lama pendidikan warga Kota Semarang (dalam tahun)",
            fontSize = 14.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        faktorKetimpangan.forEach { (judul, nilai, keterangan) ->
            PendidikanCard(judul, nilai, keterangan)
            Spacer(modifier = Modifier.height(16.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))
        BackButtonPendidikan(navController)
    }
}

@Composable
fun PendidikanCard(judul: String, nilai: Float, deskripsi: String) {
    val barColor = when {
        nilai < 1.0f -> Color(0xFFFFD6D6) // merah
        nilai < 3.0f -> Color(0xFFFFF59D) // kuning
        else -> Color(0xFFB5F2BA)         // hijau
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(14.dp)),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = judul,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF333333)
            )
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = (nilai / 10f).coerceIn(0f..1f), // diasumsikan dari 10 tahun maksimal
                color = barColor,
                trackColor = Color.LightGray,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(50))
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$deskripsi - ${String.format("%.2f", nilai)} tahun",
                fontSize = 12.sp,
                color = Color.DarkGray
            )
        }
    }
}

@Composable
fun BackButtonPendidikan(navController: NavController) {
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
