package com.example.login

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.* // Penting: Mengimpor semua dari material3
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation // Ditambahkan: Import untuk VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.login.ui.theme.LoginTheme // Asumsi ini adalah paket tema proyek Anda

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginTheme {
                // Surface kontainer menggunakan warna 'background' dari tema
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = PastelColors.background // Menggunakan latar belakang pastel
                ) {
                    ProfessionalLoginScreen()
                }
            }
        }
    }
}

// Objek untuk mendefinisikan palet warna pastel Anda
object PastelColors {
    val background = Color(0xFFF0F4C3) // Kuning Muda (Light Yellow)
    val primary = Color(0xFF90CAF9) // Biru Muda (Light Blue)
    val onPrimary = Color.White
    val onSurface = Color(0xFF212121) // Abu-abu Gelap (Dark Gray)
    val onSurfaceVariant = Color(0xFF757575) // Abu-abu (Gray)
    val outline = Color(0xFFBDBDBD) // Abu-abu Muda (Light Gray)
}

// Menambahkan anotasi @OptIn untuk mengatasi peringatan API eksperimental
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfessionalLoginScreen() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) } // State untuk visibilitas kata sandi

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .padding(top = 48.dp, bottom = 24.dp), // Menambahkan padding atas/bawah
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- 1. Branding dan Logo ---
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground), // Ganti dengan logo aplikasi Anda
            contentDescription = "Logo Aplikasi",
            modifier = Modifier
                .size(120.dp)
                .padding(bottom = 32.dp)
        )

        // --- 2. Pesan Selamat Datang/Judul ---
        Text(
            text = "Selamat Datang!",
            style = MaterialTheme.typography.headlineMedium,
            color = PastelColors.onSurface,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Silakan masuk ke akun Anda",
            style = MaterialTheme.typography.bodyLarge,
            color = PastelColors.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // --- 3. Kolom Input (Email/Nama Pengguna dan Kata Sandi) ---
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Alamat Email") },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Ikon Email", tint = PastelColors.primary) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                focusedBorderColor = PastelColors.primary,
                unfocusedBorderColor = PastelColors.outline,
                cursorColor = PastelColors.primary,
                focusedLabelColor = PastelColors.primary,
                unfocusedLabelColor = PastelColors.onSurfaceVariant
            )
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Kata Sandi") },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Ikon Kunci", tint = PastelColors.primary) },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                focusedBorderColor = PastelColors.primary,
                unfocusedBorderColor = PastelColors.outline,
                cursorColor = PastelColors.primary,
                focusedLabelColor = PastelColors.primary,
                unfocusedLabelColor = PastelColors.onSurfaceVariant
            ),
            trailingIcon = {
                val image = if (passwordVisible)
                    painterResource(id = android.R.drawable.ic_menu_view) // Ganti dengan ikon tampilkan kata sandi Anda
                else
                    painterResource(id = android.R.drawable.ic_menu_close_clear_cancel) // Ganti dengan ikon sembunyikan kata sandi Anda

                val description = if (passwordVisible) "Sembunyikan kata sandi" else "Tampilkan kata sandi"

                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(painter = image, description, tint = PastelColors.primary)
                }
            }
        )

        // --- 4. Tautan "Lupa Kata Sandi?" ---
        TextButton(
            onClick = { /* TODO: Navigasi ke layar Lupa Kata Sandi */ },
            modifier = Modifier
                .align(Alignment.End)
                .padding(top = 8.dp, bottom = 24.dp)
        ) {
            Text(
                text = "Lupa Kata Sandi?",
                color = PastelColors.primary
            )
        }

        // --- 5. Tombol Login ---
        Button(
            onClick = {
                // TODO: Lakukan aksi login dengan email dan kata sandi
                println("Mencoba login dengan Email: $email, Kata Sandi: $password")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PastelColors.primary, contentColor = PastelColors.onPrimary)
        ) {
            Text(
                text = "Masuk",
                style = MaterialTheme.typography.titleMedium,
                color = PastelColors.onPrimary
            )
        }

        // --- 6. Opsi Login Sosial ---
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "Atau masuk dengan",
            style = MaterialTheme.typography.labelMedium,
            color = PastelColors.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            // CATATAN: Anda perlu menambahkan drawable ic_google dan ic_facebook ke proyek Anda
            SocialLoginButton(
                iconResId = R.drawable.ic_google, // Ganti dengan ikon Google Anda
                text = "Google",
                onClick = { /* TODO: Tangani login Google */ }
            )
            SocialLoginButton(
                iconResId = R.drawable.facebook, // Ganti dengan ikon Facebook Anda
                text = "Facebook",
                onClick = { /* TODO: Tangani login Facebook */ }
            )
        }

        // --- 7. Tautan "Tidak punya akun?" / Daftar ---
        Spacer(modifier = Modifier.height(32.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Tidak punya akun? ")
            TextButton(onClick = { /* TODO: Navigasi ke layar Daftar */ }) {
                Text(
                    text = "Daftar",
                    color = PastelColors.primary
                )
            }
        }
    }
}

@Composable
fun SocialLoginButton(
    @DrawableRes iconResId: Int,
    text: String,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .width(150.dp)
            .height(50.dp),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, PastelColors.outline),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = PastelColors.onSurface)
    ) {
        Image(
            painter = painterResource(id = iconResId),
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = text)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfessionalLoginScreenPreview() {
    LoginTheme {
        ProfessionalLoginScreen()
    }
}