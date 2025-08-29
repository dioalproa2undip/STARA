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
fun PertanianScreen(navController: NavController){
    val faktorKetimpangan = listOf(
        Triple("Padi", 2.45f, "Penanaman Padi"),
        Triple("Jagung", 0.43f, "Penanaman Jagung"),
        Triple("Kopi", 0.32f, "Penanaman Kopi")
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally

    ){
        Text(
            text= "Pertanian Kota Semarang",
            fontSize= 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0033A0),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text= "Data Pertanian ini merupakan tahun 2020",
            fontSize= 14.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal= 12.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))

        faktorKetimpangan.forEach { (judul, nilai, keterangan) ->
            PertanianCard(judul, nilai, keterangan)
            Spacer(modifier = Modifier.height(16.dp))
        }
        Spacer(modifier = Modifier.height(24.dp))
        BackButtonPertanian(navController)
    }
}

@Composable
fun PertanianCard(judul: String, nilai: Float, deskripsi: String){
    val barColor = when{
        nilai <0.4f -> Color(0xFFB5F2BA)
        nilai <0.7f -> Color(0xFFFFF59D)
        else -> Color(0xFFFFB4B4)
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(14.dp)),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ){
        Column(
            modifier = Modifier.padding(16.dp)
        ){
            Text(
                text = judul,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF333333)
            )
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = nilai.coerceIn(0f..1f),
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
                fontSize = 12.sp,
                color = Color.DarkGray
            )
        }
    }
}
@Composable
fun BackButtonPertanian(navController: NavController){
    Button(
        onClick= {navController.popBackStack()},
        colors = ButtonDefaults.buttonColors(containerColor= Color(0xFF0033A0)),
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        shape = RoundedCornerShape(10.dp)
    ){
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