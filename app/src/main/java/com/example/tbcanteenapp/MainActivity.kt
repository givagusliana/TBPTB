package com.example.tbcanteenapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

// --- 1. Impor OrderReceivedScreen ---
import com.example.tbcanteenapp.screen.CashierScreen
import com.example.tbcanteenapp.screen.ConfirmationScreen
import com.example.tbcanteenapp.screen.EWalletScreen
import com.example.tbcanteenapp.screen.PaymentScreen
import com.example.tbcanteenapp.screen.QrisCodeScreen
import com.example.tbcanteenapp.screen.VAScreen
import com.example.tbcanteenapp.screen.OrderReceivedScreen // <--- TAMBAHKAN INI
import com.example.tbcanteenapp.ui.theme.TBCanteenAppTheme

// Definisi Rute (Routes)
object Routes {
    const val PAYMENT_SELECTION = "payment_selection"
    const val QRIS_CODE = "qris_code"
    const val VA_CODE = "va_code/{bankName}"
    const val EWALLET_CODE = "e_wallet_code/{eWalletName}"
    const val CASHIER_CODE = "cashier_code"
    const val CONFIRMATION = "confirmation"
    const val ORDER_RECEIVED = "order_received" // <--- TAMBAHKAN RUTE INI
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TBCanteenAppTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = Routes.PAYMENT_SELECTION
                    ) {
                        // Rute 1: Layar Pemilihan Pembayaran (TETAP SAMA)
                        composable(Routes.PAYMENT_SELECTION) {
                            PaymentScreen(
                                onContinueClick = { selectedOption ->
                                    when (selectedOption) {
                                        "QRIS" -> navController.navigate(Routes.QRIS_CODE)
                                        "Dana", "Ovo" -> navController.navigate("e_wallet_code/$selectedOption")
                                        "BRI", "Mandiri", "BNI", "BCA" -> navController.navigate("va_code/$selectedOption")
                                        "Kasir" -> navController.navigate(Routes.CASHIER_CODE)
                                        else -> println("Log: Opsi $selectedOption belum diimplementasikan")
                                    }
                                }
                            )
                        }

                        // Rute 2: Layar Kode Pembayaran QRIS
                        composable(Routes.QRIS_CODE) {
                            QrisCodeScreen(
                                onBackClick = { navController.popBackStack() },
                                onConfirmPayment = {
                                    navController.navigate(Routes.CONFIRMATION)
                                },
                                onSaveQrCode = {
                                    println("Log: Simpan QR Ditekan")
                                }
                            )
                        }


                        // Rute 3: Konfirmasi Pembayaran (NAVIGASI KE ORDER_RECEIVED)
                        composable(Routes.CONFIRMATION) {
                            ConfirmationScreen(
                                onBackClick = { navController.popBackStack() },
                                onTakePhoto = { /* ... */ },
                                onPickFromGallery = { /* ... */ },
                                onUploadAndFinish = {
                                    navController.navigate(Routes.ORDER_RECEIVED) // <--- UBAH KE RUTE BARU
                                }
                            )
                        }

                        // Rute 4: Virtual Account (NAVIGASI KE ORDER_RECEIVED)
                        composable(
                            route = Routes.VA_CODE,
                            arguments = listOf(navArgument("bankName") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val bankName = backStackEntry.arguments?.getString("bankName") ?: "Virtual Account"
                            VAScreen(
                                bankName = bankName,
                                onBackClick = { navController.popBackStack() },
                                onOkClick = {
                                    navController.navigate(Routes.ORDER_RECEIVED) // <--- UBAH KE RUTE BARU
                                }
                            )
                        }

                        // Rute 5: E-Wallet (NAVIGASI KE ORDER_RECEIVED)
                        composable(
                            route = Routes.EWALLET_CODE,
                            arguments = listOf(navArgument("eWalletName") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val eWalletName = backStackEntry.arguments?.getString("eWalletName") ?: "E-Wallet"
                            EWalletScreen(
                                eWalletName = eWalletName,
                                onBackClick = { navController.popBackStack() },
                                onOkClick = {
                                    navController.navigate(Routes.ORDER_RECEIVED) // <--- UBAH KE RUTE BARU
                                }
                            )
                        }

                        // Rute 6: Bayar di Kasir (TETAP SAMA)
                        composable(Routes.CASHIER_CODE) {
                            CashierScreen(
                                onBackClick = { navController.popBackStack() },
                                onConfirmPayment = {
                                    navController.navigate(Routes.CONFIRMATION)
                                }
                            )
                        }

                        // --- 3. Definisi Rute Order Received ---
                        composable(Routes.ORDER_RECEIVED) { // <--- TAMBAHKAN COMPOSABLE INI
                            OrderReceivedScreen(
                                onDetailPesananClick = {
                                    println("Log: Tampilkan Detail Pesanan")
                                    // Kembali ke layar pemilihan pembayaran (Contoh: Home)
                                    navController.popBackStack(Routes.PAYMENT_SELECTION, inclusive = false)
                                },
                                onPesanLainnyaClick = {
                                    // Kembali ke layar pemilihan pembayaran (Home)
                                    navController.popBackStack(Routes.PAYMENT_SELECTION, inclusive = false)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}