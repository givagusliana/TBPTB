package com.example.tbcanteenapp.screen

import android.widget.Toast // Import untuk Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext // Import untuk mendapatkan Context
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tbcanteenapp.R
import com.example.tbcanteenapp.ui.theme.OrangePrimary
import com.example.tbcanteenapp.ui.theme.RedDanger
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@Composable
fun QrisCodeScreen(
    onBackClick: () -> Unit,
    onConfirmPayment: () -> Unit,
    onSaveQrCode: () -> Unit
) {
    // Dapatkan Context untuk menampilkan Toast
    val context = LocalContext.current

    // Logika Simulasi Timer
    var timeLeft by remember { mutableStateOf(1200) }

    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1.seconds)
            timeLeft--
        }
    }

    val minutes = timeLeft / 60
    val seconds = timeLeft % 60
    val formattedTime = String.format("%02d:%02d", minutes, seconds)

    Scaffold(
        topBar = { QrisTopBar(onBackClick) }
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues).padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            PaymentInfoSection(
                amount = "Rp70.000",
                expiryTime = formattedTime,
                dueDate = "08:20, 10 Nov 2025"
            )
            Spacer(modifier = Modifier.height(24.dp))
            // Panggil QrisBox dengan aksi menampilkan Toast
            QrisBox(
                onSaveQrCode = {
                    onSaveQrCode() // Panggil aksi log di MainActivity (opsional)
                    Toast.makeText(context, "Kode QR berhasil disimpan ke galeri.", Toast.LENGTH_SHORT).show()
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Ketuk \"Simpan Kode QR\" atau ambil tangkapan layar untuk menyimpan kode QR ke ponsel anda",
                fontSize = 12.sp,
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))
            ConfirmPaymentButton(onConfirmPayment)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// --- Komponen Pembantu ---
// (Fungsi-fungsi di bawah ini tidak berubah kecuali QrisBox yang kini menerima lambda)

@Composable
fun QrisTopBar(onBackClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxWidth().height(80.dp).background(OrangePrimary)
    ) {
        Row(
            modifier = Modifier.fillMaxHeight().padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(imageVector = Icons.Filled.ArrowBack, contentDescription = "Kembali", tint = Color.White)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Kode pembayaran", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PaymentInfoSection(amount: String, expiryTime: String, dueDate: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column {
            Text(text = "Menunggu pembayaran", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Text(text = amount, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(painter = painterResource(id = R.drawable.ic_timer), contentDescription = "Expired", tint = RedDanger, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "Kadaluwarsa dalam ", fontSize = 12.sp)
                Text(text = expiryTime, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = RedDanger)
            }
            Text(text = "Jatuh tempo pada $dueDate", fontSize = 12.sp, color = Color.Gray)
        }
        Icon(painter = painterResource(id = R.drawable.ic_clock), contentDescription = "Jam", tint = OrangePrimary, modifier = Modifier.size(50.dp))
    }
}

@Composable
fun QrisBox(onSaveQrCode: () -> Unit) { // Komponen ini sekarang hanya menerima lambda
    Card(
        modifier = Modifier.fillMaxWidth(), elevation = 4.dp, shape = RoundedCornerShape(8.dp), backgroundColor = Color.White
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Image(painter = painterResource(id = R.drawable.logo_qris), contentDescription = "QRIS Logo", modifier = Modifier.height(16.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "QRIS", fontWeight = FontWeight.SemiBold)
            }
            Divider(modifier = Modifier.padding(vertical = 8.dp))

            Image(painter = painterResource(id = R.drawable.qr_code), contentDescription = "QR Code", modifier = Modifier.size(250.dp).padding(vertical = 16.dp))

            Button(
                onClick = onSaveQrCode, // Aksi dipanggil di sini
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary), shape = RoundedCornerShape(8.dp)
            ) {
                Spacer(modifier = Modifier.width(8.dp))
                Text("Simpan kode QR", color = Color.White, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun ConfirmPaymentButton(onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick, modifier = Modifier.fillMaxWidth().height(50.dp),
        shape = RoundedCornerShape(8.dp), border = BorderStroke(1.dp, OrangePrimary)
    ) {
        Text(text = "Konfirmasi pembayaran", color = OrangePrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}