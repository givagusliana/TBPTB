package com.example.tbcanteenapp.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.RadioButton
import androidx.compose.material.RadioButtonDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tbcanteenapp.R // Import R dari paket utama

// Warna utama
val OrangePrimary = Color(0xFFF78F1E)

@Composable
fun PaymentScreen(onContinueClick: (selectedOption: String) -> Unit) {
    // State untuk melacak opsi pembayaran yang dipilih
    var selectedOption by remember { mutableStateOf<String>("QRIS") } // Default ke QRIS

    Scaffold(
        topBar = { PaymentTopBar() },
        bottomBar = {
            ContinueButton(onClick = {
                onContinueClick(selectedOption) // Panggil fungsi navigasi
            })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .background(Color(0xFFF0F0F0))
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // 1. E-Wallet
            PaymentCategoryCard(title = "E-Wallet") {
                PaymentOption(
                    label = "Dana",
                    logoResId = R.drawable.logo_dana, // GANTI ID
                    isSelected = selectedOption == "Dana",
                    onSelect = { selectedOption = "Dana" }
                )
                Divider(color = Color(0xFFE0E0E0), thickness = 1.dp, modifier = Modifier.padding(horizontal = 16.dp))
                PaymentOption(
                    label = "Ovo",
                    logoResId = R.drawable.logo_ovo, // GANTI ID
                    isSelected = selectedOption == "Ovo",
                    onSelect = { selectedOption = "Ovo" }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 2. Bayar di Kasir
            PaymentCategoryCard(title = "Bayar di kasir") {
                PaymentOption(
                    label = "Bayar di kasir",
                    logoResId = null,
                    isSelected = selectedOption == "Kasir",
                    onSelect = { selectedOption = "Kasir" }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 3. QRIS
            PaymentCategoryCard(title = "QRIS") {
                PaymentOption(
                    label = "QRIS",
                    logoResId = null,
                    isSelected = selectedOption == "QRIS",
                    onSelect = { selectedOption = "QRIS" },
                    content = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = R.drawable.logo_qris), // GANTI ID
                                contentDescription = "Logo QRIS",
                                modifier = Modifier.width(60.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "QRIS", fontSize = 16.sp)
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 4. Virtual Account
            PaymentCategoryCard(title = "Virtual Account") {
                VirtualAccountOption(label = "Bank BRI", logoResId = R.drawable.logo_bri, isSelected = selectedOption == "BRI", onSelect = { selectedOption = "BRI" }) // GANTI ID
                Divider(color = Color(0xFFE0E0E0), thickness = 1.dp, modifier = Modifier.padding(horizontal = 16.dp))
                VirtualAccountOption(label = "Bank Mandiri", logoResId = R.drawable.logo_mandiri, isSelected = selectedOption == "Mandiri", onSelect = { selectedOption = "Mandiri" }) // GANTI ID
                Divider(color = Color(0xFFE0E0E0), thickness = 1.dp, modifier = Modifier.padding(horizontal = 16.dp))
                VirtualAccountOption(label = "Bank BNI", logoResId = R.drawable.logo_bni, isSelected = selectedOption == "BNI", onSelect = { selectedOption = "BNI" }) // GANTI ID
                Divider(color = Color(0xFFE0E0E0), thickness = 1.dp, modifier = Modifier.padding(horizontal = 16.dp))
                VirtualAccountOption(label = "Bank BCA", logoResId = R.drawable.logo_bca, isSelected = selectedOption == "BCA", onSelect = { selectedOption = "BCA" }) // GANTI ID
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// --- Komponen Pembantu ---

@Composable
fun PaymentTopBar() {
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
            IconButton(onClick = { /* Handle kembali */ }) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Kembali",
                    tint = Color.White
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Pembayaran",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun PaymentCategoryCard(title: String, content: @Composable () -> Unit) {
    Column {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(OrangePrimary, RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                .padding(vertical = 8.dp, horizontal = 16.dp)
        ) {
            Text(
                text = title,
                color = Color.White,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
        }
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(bottomStart = 8.dp, bottomEnd = 8.dp),
            elevation = 2.dp
        ) {
            Column(modifier = Modifier.padding(vertical = 4.dp)) {
                content()
            }
        }
    }
}

@Composable
fun PaymentOption(
    label: String,
    logoResId: Int?,
    isSelected: Boolean,
    onSelect: () -> Unit,
    content: @Composable () -> Unit = {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (logoResId != null) {
                Image(
                    painter = painterResource(id = logoResId),
                    contentDescription = null,
                    modifier = Modifier.size(30.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(text = label, fontSize = 16.sp)
        }
    }
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() }
            .padding(vertical = 12.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        content()
        RadioButton(
            selected = isSelected,
            onClick = onSelect,
            colors = RadioButtonDefaults.colors(selectedColor = OrangePrimary)
        )
    }
}

@Composable
fun VirtualAccountOption(
    label: String,
    logoResId: Int,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() }
            .padding(vertical = 8.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = logoResId),
                contentDescription = null,
                modifier = Modifier
                    .width(40.dp)
                    .height(20.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = label, fontSize = 16.sp)
        }
        RadioButton(
            selected = isSelected,
            onClick = onSelect,
            colors = RadioButtonDefaults.colors(selectedColor = OrangePrimary)
        )
    }
}

@Composable
fun ContinueButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Button(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                text = "Lanjutkan",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPaymentScreen() {
    PaymentScreen(onContinueClick = {})
}