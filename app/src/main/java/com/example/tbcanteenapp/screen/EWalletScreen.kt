package com.example.tbcanteenapp.screen

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import com.example.tbcanteenapp.ui.theme.OrangePrimary
import com.example.tbcanteenapp.ui.theme.RedDanger
import com.example.tbcanteenapp.ui.theme.GreenSuccess
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

// Helper function untuk mendapatkan resource ID logo E-Wallet
@Composable
fun getEWalletLogoResource(eWalletName: String): Int {
    return when (eWalletName.toLowerCase()) {
        "dana" -> R.drawable.logo_dana // sesuaikan dengan nama file drawable Anda
        "ovo" -> R.drawable.logo_ovo // sesuaikan dengan nama file drawable Anda
        else -> R.drawable.logo_dana // Default atau placeholder
    }
}

// Helper function untuk mendapatkan kode pembayaran (simulasi)
fun getPaymentCode(eWalletName: String): String {
    return when (eWalletName.toLowerCase()) {
        "dana" -> "20241105DANA12345"
        "ovo" -> "20241105OVO54321"
        else -> "PAYMENTCODE12345"
    }
}

@Composable
fun EWalletScreen(
    eWalletName: String,
    onBackClick: () -> Unit,
    onOkClick: () -> Unit
) {
    // Data Placeholder
    val paymentCode = getPaymentCode(eWalletName)
    val totalPayment = "Rp70.000"
    val dueDate = "15 Desember 2025, 14:55"

    // STATE UNTUK TIMER (Simulasi 10 menit = 600 detik)
    var timeLeft by remember { mutableStateOf(600) }

    // LOGIKA HITUNG MUNDUR
    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1.seconds)
            timeLeft--
        }
    }

    // Konversi Detik ke format Menit, Detik
    val minutes = timeLeft / 60
    val seconds = timeLeft % 60
    val formattedDuration = String.format("%02d menit %02d detik", minutes, seconds)

    Scaffold(
        topBar = { EWalletPaymentTopBar(onBackClick) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()) // Agar dapat di-scroll
        ) {
            // 1. Header Informasi Pembayaran
            PaymentSummaryCardEWallet(totalPayment, formattedDuration, dueDate)

            Spacer(modifier = Modifier.height(16.dp))

            // 2. E-Wallet Info
            EWalletCodeCard(eWalletName, paymentCode)

            Spacer(modifier = Modifier.height(16.dp))

            // 3. Petunjuk Pembayaran (Accordion)
            EWalletInstructions(eWalletName)

            Spacer(modifier = Modifier.height(24.dp))

            // 4. Tombol OK
            OkButtonEWallet(onOkClick)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun EWalletPaymentTopBar(onBackClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .background(OrangePrimary)
    ) {
        Row(
            modifier = Modifier
                .fillMaxHeight()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            androidx.compose.material3.IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Kembali",
                    tint = Color.White
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Pembayaran E-Wallet",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun PaymentSummaryCardEWallet(totalPayment: String, dueDuration: String, dueDate: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = 2.dp,
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Total Pembayaran", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                Text(text = totalPayment, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Bayar Dalam", fontSize = 12.sp, color = Color.Gray)
            Text(text = dueDuration, fontSize = 14.sp, color = RedDanger)
            Text(text = "Jatuh tempo $dueDate", fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun EWalletCodeCard(eWalletName: String, paymentCode: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = 2.dp,
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Logo dan Nama E-Wallet
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = getEWalletLogoResource(eWalletName)),
                    contentDescription = "Logo E-Wallet $eWalletName",
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Bayar via $eWalletName", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(text = "Kode Pembayaran", fontSize = 12.sp, color = Color.Gray)

            // Kode Pembayaran dan Tombol Salin
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = paymentCode, fontSize = 18.sp, color = RedDanger, fontWeight = FontWeight.Bold)
                Text(
                    text = "Salin",
                    fontSize = 14.sp,
                    color = GreenSuccess,
                    modifier = Modifier.clickable { /* Aksi Salin */ }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Catatan Verifikasi
            Text(text = "Anda akan diarahkan ke aplikasi $eWalletName. Jika tidak, salin kode ini dan buka aplikasi $eWalletName secara manual.", fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun EWalletInstructions(eWalletName: String) {
    Column {
        InstructionAccordionEWallet(title = "Petunjuk Pembayaran $eWalletName") {
            Text(text = "1. Salin kode pembayaran di atas.", fontSize = 14.sp)
            Text(text = "2. Buka aplikasi $eWalletName.", fontSize = 14.sp)
            Text(text = "3. Pilih menu Kirim/Bayar.", fontSize = 14.sp)
            Text(text = "4. Masukkan kode pembayaran dan konfirmasi.", fontSize = 14.sp)
        }
    }
}

@Composable
fun InstructionAccordionEWallet(title: String, content: @Composable () -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(Color.White)
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = !expanded }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = title, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            Icon(
                imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = if (expanded) "Tutup" else "Buka"
            )
        }

        if (expanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 12.dp)
                    .animateContentSize(animationSpec = tween(300))
            ) {
                content()
            }
        }
        Spacer(modifier = Modifier.fillMaxWidth().height(1.dp).background(Color.LightGray.copy(alpha = 0.5f)))
    }
}

@Composable
fun OkButtonEWallet(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = "OK",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}