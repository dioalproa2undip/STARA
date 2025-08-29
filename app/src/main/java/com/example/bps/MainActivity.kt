package com.example.bps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.geometry.Offset

import androidx.navigation.NavController
import androidx.navigation.compose.*
import com.example.bps.ui.theme.BpsTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BpsTheme {
                val navController = rememberNavController()
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF5F7FA)
                ) {
                    NavHost(navController = navController, startDestination = "main") {
                        composable("main") { MainScreen(navController) }
                        composable("ipm, ipg & idg") { IpmIpgIdgScreen(navController) }
                        composable("ekonomi") { PertumbuhanEkonomiScreen(navController) }
                        composable("pendidikanaps"){ APSScreen() }
                        composable("apmpendidikan"){APMScreen()}
                        composable("kemiskinan_kota") { KemiskinanKotaScreen(navController) }
                        composable("kemiskinan_provinsi") { KemiskinanProvinsiScreen(navController) }
                        composable("buruh"){ BuruhScreen() }
                        composable("persentaseangkatankerja"){ PersentaseAngkatanKerjaScreen(navController) }
                        composable("lapkerjautama"){LapanganKerjaUtamaProvinsiScreen()}
                        composable("bak"){ BAKScreen(navController) }
                        composable("ginirasio"){GinRasScreen()}
                        composable("lapangan"){ PersentasePendudukBekerjaJaLap(navController)}
                        composable("pendidikan") { PendidikannScreen(navController) }
                        composable("pertanian") { PertanianScreen(navController) }
                        composable("tenagakota") { TenagaKotaSemarangScreen(navController) }
                        composable("tenagaprov") { TenagaProvScreen(navController) }
                        composable("inflasiprov") { InflasiProvinsiScreen(navController) }
                        composable("penduduk") {PendudukScreen(navController)}
                        composable("terbukapengangguran"){ TingkatPengangguranTerbukaScreen(navController) }
                        composable("umuranggur"){JumlahPengangguranUmurScreen()}
                        composable("umk"){ UMKScreen(navController) }
                        composable("gaji"){ GajiBersihScreen(navController) }
                        composable("impscreen"){ IPMScreen() }
                        composable("ipmtabel"){ IPMTABELScreen() }
                        composable("genderper"){GenderEqualityChartScreen()}
                        composable("ipmjatengg"){IPMJatengScreen(navController)}
                        composable("UHHIPM"){IPMUHHScreen(navController)}
                        composable("IPMTABEL"){IPMSELPROVScreen(navController)}
                        composable("IDGJateng"){IDGJawaTengahScreen()}
                        composable("TPAKTPK"){TPAKTPTScreen()}
                        composable("inflasidata"){InflasiKotaScreen()}
                        composable("TPTProv"){TPAKTPTPROVScreen()}
                        composable("umurpenduduk"){PopulationPyramidScreen()}
                        composable("jumlahpenduduk"){JumlahPendudukScreen()}
                        composable("pendudukprovjateng"){JumlahPendudukJatengScreen()}
                        composable("kelompokkerja"){KelompokKerjaScreen()}
                    }
                }
            }
        }
    }
}


@Composable
fun MainScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF0033A0), Color(0xFFFF9900))
                )
            )
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Selamat Datang di BPS Kota Semarang",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            style = TextStyle(
                color = Color.White,
                shadow = Shadow(
                    color = Color.Black.copy(alpha = 0.35f),
                    offset = Offset(2f, 2f),
                    blurRadius = 4f
                )

            ),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = "Kualitas Data Adalah Kepercayaan Insan Yang Harus Diwujudkan",
            fontSize = 16.sp,
            color = Color.White.copy(alpha = 0.9f),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        MenuGrid(navController)
    }
}

@Composable
fun MenuGrid(navController: NavController) {
    val menuItems = listOf(
        Triple("Tenaga Kerja", Icons.Default.Work, "tenagaprov"),
        Triple("IPM, IPG & IDG", Icons.Default.Money, "ipm, ipg & idg"),
        Triple("Gini Rasio dan Kemiskinan", Icons.Default.Work, "ginirasio"),
        Triple("Inflasi", Icons.Default.Work, "inflasidata"),
        Triple("Pertumbuhan Ekonomi", Icons.Default.GroupRemove, "ekonomi"),
        Triple("Pendidikan", Icons.Default.School, "pendidikan"),
        Triple("Penduduk", Icons.Default.People, "penduduk")
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(menuItems) { (title, icon, route) ->
            AnimatedMenuItem(title, icon) {
                if (route.isNotEmpty()) navController.navigate(route)
            }
        }
    }
}

@Composable
fun AnimatedMenuItem(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(targetValue = if (pressed) 0.95f else 1f)

    val colors = listOf(
        Color(0xFF4CAF50), Color(0xFFFF9800), Color(0xFF2196F3),
        Color(0xFFE91E63), Color(0xFF9C27B0), Color(0xFF009688)
    )
    val randomColor = remember { colors[Random.nextInt(colors.size)] }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .scale(scale)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                pressed = true
                onClick()
                pressed = false
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = randomColor),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = Color.White,
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }
    }
}


@Composable
fun MenuItem(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = Color(0xFFFF9900),
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF0033A0),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun SectionScreen(
    title: String,
    navController: NavController,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0033A0),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            textAlign = TextAlign.Center
        )
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            content()
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0033A0)),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Backpack,
                contentDescription = "Kembali",
                tint = Color.White
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Kembali ke Menu Utama",
                color = Color.White,
                fontSize = 16.sp
            )
        }
    }
}







@Composable
fun PendidikannScreen(navController: NavController){
    SectionScreen(
        title = "Pendidikan",
        navController = navController
    ){
        MenuItem("APS Menurut Kelompok Usia Sekolah", Icons.Default.School){
            navController.navigate("pendidikanaps")

        }
        MenuItem("APM dan Angka Partisipasi Kasar Kota Semarang", Icons.Default.Public){
            navController.navigate("apmpendidikan")

        }

    }

}






@Composable
fun TenagaProvScreen(navController: NavController) {
    val menuItems = listOf(
        Triple(
            "Persentase Usia Kerja 15+ Tahun",
            Icons.Default.Icecream,
            { navController.navigate("lapkerjautama") }
        ),
        Triple(
            "Jumlah Usia Kerja Kota Semarang",
            Icons.Default.People,
            { navController.navigate("umuranggur") }
        ),
        Triple(
            "Kondisi Ketenagakerjaan Jawa Tengah ",
            Icons.Default.PeopleAlt,
            { navController.navigate("bak") }
        )

    )

    SectionScreen(
        title = "Provinsi Jawa Tengah",
        navController = navController
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 15.dp)
        ) {
            items(menuItems) { (title, icon, onClick) ->
                BlueCardMenuItem(title, icon, onClick)
            }
        }
    }
}

@Composable
fun BlueCardMenuItem(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .aspectRatio(1f)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2196F3)), // biru terang
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }
    }
}







@Composable
fun TenagaKotaSemarangScreen(navController: NavController) {
    SectionScreen(
        title = "Tenaga Kerja Kota Semarang",
        navController = navController
    ){

        MenuItem("Angkatan Kerja", Icons.Default.Public){
            navController.navigate("angkatankerja")
        }
    }
}

@Composable fun IpmIpgIdgScreen(navController: NavController) { /* ... */
    val menuItems = listOf(
        Triple(
            "IPM",
                Icons.Default.Money,
            {navController.navigate("impscreen")}
        ),
        Triple(
            "IPG",
                Icons.Default.Public,
            {navController.navigate("ipmtabel")}
        ),
        Triple(
            "IDG",
                Icons.Default.ViewAgenda,
            {navController.navigate("genderper")}
        )


    )
    SectionScreen(
        title = "",
        navController = navController
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
        ) {
            items(menuItems) { (title, icon, onClick) ->
                BlueCardMenuItem(title, icon, onClick)
            }


        }
    }
}

@Composable
fun PertumbuhanEkonomiScreen(navController: NavController) {
    SectionScreen(
        title = "Pertumbuhan Ekonomi",
        navController = navController
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            MenuItem(
                title = "Pertumbuhan Ekonomi Triwulan Menurut Lapangan Usaha",
                icon = Icons.Default.AttachMoney,
                onClick = {}
            )
            MenuItem(
                title = "Pertumbuhan Ekonomi Triwulan Menurut Pengeluaran",
                icon = Icons.Default.Public,
                onClick = {}
            )
        }
    }
}

// 1. Data class untuk menu



@Composable
fun PendudukScreen(navController: NavController){
   val menuItems = listOf(
       Triple(
           "Penduduk Kota Semarang Menurut Kelompok Umur",
           Icons.Default.People,
           {navController.navigate("umurpenduduk")}
       ),
       Triple(
           "Penduduk kota Semarang Menurut Kecamatan",
           Icons.Default.DataUsage,
           {navController.navigate("jumlahpenduduk")}
       ),
       Triple(
           "Penduduk Kab/Kota di Jawa Tengah hasil Sensus",
           Icons.Default.Public,
           {navController.navigate("pendudukprovjateng")}
       )
   )
    SectionScreen(
        title= "",
        navController = navController
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)

        ) {
            items(menuItems){(title, icon, Onclick) ->
                BlueCardMenuItem(title,icon, Onclick)
            }
        }

    }
}



// ... dan lain-lain

@Preview(showBackground = true)
@Composable
fun PreviewNoAppBar() {
    BpsTheme {
        MainScreen(navController = rememberNavController())
    }
}
