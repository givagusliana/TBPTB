package com.example.tbcanteenapp.screen

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tbcanteenapp.R
import com.example.tbcanteenapp.ui.theme.OrangePrimary // IMPORT DARI TEMA
import com.example.tbcanteenapp.ui.theme.RedDanger // IMPORT DARI TEMA
import com.example.tbcanteenapp.ui.theme.GreenSuccess // IMPORT DARI TEMA
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

// Helper function untuk mendapatkan resource ID logo bank
@Composable
fun getBankLogoResource(bankName: String): Int {
    return when (bankName.toLowerCase()) {
        "mandiri" -> R.drawable.logo_mandiri
        "bni" -> R.drawable.logo_bni
        "bri" -> R.drawable.logo_bri
        "bca" -> R.drawable.logo_bca
        else -> R.drawable.logo_mandiri
    }
}

@Composable
fun VAScreen(
    bankName: String,
    onBackClick: () -> Unit,
    onOkClick: () -> Unit
) {
    // Data Placeholder
    val vaNumber = "876 0567 7635 7284"
    val totalPayment = "Rp70.000"
    val dueDate = "15 Desember 2025, 14:55"

    // STATE UNTUK TIMER (24 jam = 86400 detik)
    var timeLeft by remember { mutableStateOf(86400) }

    // LOGIKA HITUNG MUNDUR
    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1.seconds)
            timeLeft--
        }
    }

    // Konversi Detik ke format Jam, Menit, Detik
    val hours = timeLeft / 3600
    val minutes = (timeLeft % 3600) / 60
    val seconds = timeLeft % 60
    val formattedDuration = String.format("%02d jam %02d menit %02d detik", hours, minutes, seconds)

    Scaffold(
        topBar = { VAPaymentTopBar(onBackClick) }
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues).padding(horizontal = 16.dp)
        ) {
            PaymentSummaryCard(totalPayment, formattedDuration, dueDate)

            Spacer(modifier = Modifier.height(16.dp))

            VirtualAccountCard(bankName, vaNumber)

            Spacer(modifier = Modifier.height(16.dp))

            TransferInstructions()

            Spacer(modifier = Modifier.weight(1f))

            OkButton(onOkClick)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// --- Komponen Pembantu (Termasuk fungsi yang dimodifikasi) ---

@Composable
fun VAPaymentTopBar(onBackClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxWidth().height(80.dp).background(OrangePrimary)
    ) {
        Row(
            modifier = Modifier.fillMaxHeight().padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            androidx.compose.material3.IconButton(onClick = onBackClick) {
                Icon(imageVector = Icons.Filled.ArrowBack, contentDescription = "Kembali", tint = Color.White)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Kode pembayaran", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PaymentSummaryCard(totalPayment: String, dueDuration: String, dueDate: String) {
    Card(
        modifier = Modifier.fillMaxWidth(), elevation = 2.dp, shape = RoundedCornerShape(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Total Pembayaran", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                Text(text = totalPayment, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Bayar Dalam", fontSize = 12.sp, color = Color.Gray)
            Text(text = dueDuration, fontSize = 14.sp, color = RedDanger) // DURATION DINAMIS
            Text(text = "Jatuh tempo $dueDate", fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun VirtualAccountCard(bankName: String, vaNumber: String) {
    Card(
        modifier = Modifier.fillMaxWidth(), elevation = 2.dp, shape = RoundedCornerShape(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(painter = painterResource(id = getBankLogoResource(bankName)), contentDescription = "Logo Bank $bankName", modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Bayar ${bankName} (Virtual Account)", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = "No Rek/Virtual Account", fontSize = 12.sp, color = Color.Gray)
            Row(
                modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = vaNumber, fontSize = 18.sp, color = RedDanger, fontWeight = FontWeight.Bold)
                Text(text = "Salin", fontSize = 14.sp, color = GreenSuccess, modifier = Modifier.clickable { /* Aksi Salin */ })
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = "Proses verifikasi kurang dari 10 menit setelah pembayaran berhasil", fontSize = 12.sp, color = Color.Gray)
            Text(text = "Bayar pesanan ke Virtual Account di atas sebelum membuat pesanan kembali dengan Virtual Account agar nomor tetap sama", fontSize = 12.sp, color = Color.Gray)
            Text(text = "Hanya menerima dari Bank Mandiri", fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun TransferInstructions() {
    Column {
        InstructionAccordion(title = "Petunjuk Transfer mBanking") {
            Text(text = "1. Buka aplikasi mBanking Bank Anda.", fontSize = 14.sp)
            Text(text = "2. Pilih menu Transfer atau Pembayaran.", fontSize = 14.sp)
            Text(text = "3. Masukkan nomor Virtual Account di atas.", fontSize = 14.sp)
        }
        InstructionAccordion(title = "Petunjuk Transfer ATM") {
            Text(text = "1. Kunjungi ATM terdekat.", fontSize = 14.sp)
            Text(text = "2. Masukkan kartu dan PIN Anda.", fontSize = 14.sp)
            Text(text = "3. Pilih menu Transfer atau Pembayaran.", fontSize = 14.sp)
        }
    }
}

@Composable
fun InstructionAccordion(title: String, content: @Composable () -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color.White).padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().clickable { expanded = !expanded }.padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = title, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            Icon(imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = if (expanded) "Tutup" else "Buka")
        }

        if (expanded) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 12.dp)
                    .animateContentSize(animationSpec = tween(300))
            ) { content() }
        }
        Spacer(modifier = Modifier.fillMaxWidth().height(1.dp).background(Color.LightGray.copy(alpha = 0.5f)))
    }
}

@Composable
fun OkButton(onClick: () -> Unit) {
    Button(
        onClick = onClick, modifier = Modifier.fillMaxWidth().height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary), shape = RoundedCornerShape(8.dp)
    ) {
        Text(text = "OK", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
    }
}