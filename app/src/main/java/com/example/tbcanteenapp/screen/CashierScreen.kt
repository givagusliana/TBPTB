package com.example.tbcanteenapp.screen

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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tbcanteenapp.R
import com.example.tbcanteenapp.ui.theme.OrangePrimary
import com.example.tbcanteenapp.ui.theme.RedDanger

@Composable
fun CashierScreen(
    onBackClick: () -> Unit,
    onConfirmPayment: () -> Unit // Digunakan untuk tombol "Selesai" atau "Konfirmasi"
) {
    Scaffold(
        topBar = { CashierTopBar(onBackClick) }
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues).padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Informasi Pembayaran (Tanpa Timer)
            CashierInfoSection(amount = "Rp70.000")

            Spacer(modifier = Modifier.height(24.dp))

            // Box Kode QR
            CashierQrBox()

            Spacer(modifier = Modifier.height(16.dp))

            // Instruksi
            Text(
                text = "Silahkan tunjukkan QR ini ke staff kasir kami untuk menyelesaikan pesanan Anda.",
                fontSize = 14.sp,
                color = Color.Black,
                modifier = Modifier.padding(horizontal = 12.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))
            CashierFinishButton(onConfirmPayment)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// --- Komponen Pembantu ---

@Composable
fun CashierTopBar(onBackClick: () -> Unit) {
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
            Text(text = "Bayar di Kasir", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun CashierInfoSection(amount: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column {
            Text(text = "Kode Pesanan", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Text(text = amount, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Pembayaran akan diverifikasi oleh Kasir", fontSize = 12.sp, color = Color.Gray)
        }
        Icon(
            painter = painterResource(id = R.drawable.cashier), // Ganti dengan ikon Kasir jika ada
            contentDescription = "Kasir",
            tint = OrangePrimary,
            modifier = Modifier.size(50.dp)
        )
    }
}

@Composable
fun CashierQrBox() {
    Card(
        modifier = Modifier.fillMaxWidth(), elevation = 4.dp, shape = RoundedCornerShape(8.dp), backgroundColor = Color.White
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Kode Kasir", fontWeight = FontWeight.SemiBold)
            }
            Divider(modifier = Modifier.padding(vertical = 8.dp))

            // Kode QR Kasir
            Image(
                painter = painterResource(id = R.drawable.qr_code), // Gunakan placeholder QR yang sama
                contentDescription = "Cashier QR Code",
                modifier = Modifier.size(250.dp).padding(vertical = 16.dp)
            )

            Text(
                text = "ID Order: #TB-7890123", // Kode identifikasi unik
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}

@Composable
fun CashierFinishButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = RedDanger), // Warna Merah untuk tombol 'Batalkan' atau 'Selesai'
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(text = "Batalkan Pesanan", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
    Spacer(modifier = Modifier.height(8.dp))
    OutlinedButton(
        onClick = onClick, // Aksi Selesai (Jika Staff sudah konfirmasi)
        modifier = Modifier.fillMaxWidth().height(50.dp),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, OrangePrimary)
    ) {
        Text(text = "Selesai (Konfirmasi Staff)", color = OrangePrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}