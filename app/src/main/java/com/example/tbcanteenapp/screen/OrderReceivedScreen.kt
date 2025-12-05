package com.example.tbcanteenapp.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tbcanteenapp.R
import com.example.tbcanteenapp.ui.theme.OrangePrimary

@Composable
fun OrderReceivedScreen(
    onDetailPesananClick: () -> Unit,
    onPesanLainnyaClick: () -> Unit
) {
    Scaffold(
        topBar = { OrderReceivedTopBar() }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Ilustrasi Checkmark Besar
            // Asumsi: Anda memiliki drawable untuk checkmark besar, jika tidak, gunakan R.drawable.ic_success_large
            Image(
                painter = painterResource(id = R.drawable.ic_success),
                contentDescription = "Success Checkmark",
                modifier = Modifier.size(150.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Judul
            Text(
                text = "Pesanan Diterima",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = OrangePrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Deskripsi
            Text(
                text = "Pesananmu sudah diterima dan akan segera dipersiapkan, silahkan menunggu dengan santuy ya..",
                fontSize = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Tombol Detail Pesanan (Outlined)
            OutlinedButton(
                onClick = onDetailPesananClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(8.dp),
                ) {
                Text(text = "Detail Pesanan", color = Color.Black, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tombol Pesan Lainnya (Primary)
            Button(
                onClick = onPesanLainnyaClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(text = "Pesan Lainnya", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun OrderReceivedTopBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(Color.White)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {

    }
}

// Tambahkan placeholder drawable ic_success_large di res/drawable
// @Preview(showBackground = true)
// @Composable
// fun PreviewOrderReceivedScreen() {
//     OrderReceivedScreen(onDetailPesananClick = {}, onPesanLainnyaClick = {})
// }