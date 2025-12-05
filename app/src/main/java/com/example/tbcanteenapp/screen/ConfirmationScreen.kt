package com.example.tbcanteenapp.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import com.example.tbcanteenapp.R // Import R dari paket utama

@Composable
fun ConfirmationScreen(
    onBackClick: () -> Unit,
    onTakePhoto: () -> Unit,
    onPickFromGallery: () -> Unit,
    onUploadAndFinish: () -> Unit
) {
    Scaffold(
        topBar = { ConfirmationTopBar(onBackClick) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Teks Header
            Text(
                text = "Terimakasih kami telah menerima pembayaran anda. Mohon unggah bukti pembayaran anda dibawah ini.",
                fontSize = 14.sp,
                color = Color.Black,
                modifier = Modifier.padding(horizontal = 8.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Kotak Unggah Bukti
            UploadBox(onTakePhoto = onTakePhoto, onPickFromGallery = onPickFromGallery)

            Spacer(modifier = Modifier.height(48.dp))

            // Tombol Unggah dan Selesai
            UploadAndFinishButton(onUploadAndFinish)
        }
    }
}

@Composable
fun ConfirmationTopBar(onBackClick: () -> Unit) {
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
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Kembali",
                    tint = Color.White
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Konfirmasi pembayaran",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun UploadBox(onTakePhoto: () -> Unit, onPickFromGallery: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth(0.9f) // Ukuran kartu sedikit lebih kecil
            .height(250.dp),
        elevation = 4.dp,
        shape = RoundedCornerShape(8.dp),
        backgroundColor = Color.White
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            // Opsi 1: Ambil Foto
            UploadOption(
                iconResId = R.drawable.camera, // GANTI ID
                label = "Ambil foto bukti pembayaran",
                onClick = onTakePhoto
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "atau", fontSize = 12.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))

            // Opsi 2: Pilih dari Galeri
            UploadOption(
                iconResId = R.drawable.gallery, // GANTI ID
                label = "Pilih dari galeri",
                onClick = onPickFromGallery
            )
        }
    }
}

@Composable
fun UploadOption(iconResId: Int, label: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth(0.8f)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = iconResId),
            contentDescription = null,
            tint = Color.Gray,
            modifier = Modifier.size(36.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = label, fontSize = 16.sp, color = Color.Black)
    }
}

@Composable
fun UploadAndFinishButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth(0.5f) // Tombol terlihat lebih kecil di tengah
            .height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = "Unggah dan selesai",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewConfirmationScreen() {
    ConfirmationScreen(onBackClick = {}, onTakePhoto = {}, onPickFromGallery = {}, onUploadAndFinish = {})
}