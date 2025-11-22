package com.example.literack.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.literack.data.DiscordBackground
import com.literack.data.DiscordCard
import com.literack.data.DiscordDestructive
import com.literack.data.DiscordInput
import com.literack.data.DiscordMuted
import com.literack.data.DiscordPrimary
import com.literack.viewmodel.AuthViewModel
import com.literack.viewmodel.AuthUiState
import com.literack.Routes

@Composable
fun LoginScreen(
    viewModel: AuthViewModel,
    onNavigateToRegister: () -> Unit,
    onLoginSuccess: () -> Unit
) {
    val uiState = viewModel.uiState
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Auto-navigate on successful login (check state after network calls)
    LaunchedEffect(uiState.isLoggedIn) {
        if (uiState.isLoggedIn) {
            onLoginSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DiscordBackground)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .sizeIn(maxWidth = 400.dp)
                .border(1.dp, Color(0xFF202225), RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = DiscordCard)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Logo/Icon Placeholder (using the primary color)
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(DiscordInput, RoundedCornerShape(50))
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Placeholder for LoginIcon (lucide-react icon)
                    Text(text = "🔑", fontSize = 32.sp, color = DiscordPrimary)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Literack",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Kelola koleksi buku Anda",
                    color = DiscordMuted,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(24.dp))

                // Error Message
                uiState.error?.let {
                    Text(
                        text = it,
                        color = DiscordDestructive,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(DiscordDestructive.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
                            .border(1.dp, DiscordDestructive.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                            .padding(12.dp),
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Email Input
                AuthTextField(
                    label = "Email",
                    value = email,
                    onValueChange = { email = it },
                    placeholder = "email@example.com"
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Password Input
                AuthTextField(
                    label = "Password",
                    value = password,
                    onValueChange = { password = it },
                    placeholder = "••••••••",
                    isPassword = true
                )
                Spacer(modifier = Modifier.height(24.dp))

                // Login Button
                Button(
                    onClick = { viewModel.handleLogin(email, password, onLoginSuccess) },
                    enabled = !uiState.isLoading,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DiscordPrimary,
                        disabledContainerColor = DiscordPrimary.copy(alpha = 0.5f)
                    )
                ) {
                    Text(
                        text = if (uiState.isLoading) "Logging in..." else "Login",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Navigation to Register
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(text = "Belum punya akun? ", color = DiscordMuted, fontSize = 14.sp)
                    TextButton(onClick = onNavigateToRegister) {
                        Text(
                            text = "Daftar di sini",
                            color = DiscordPrimary,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}