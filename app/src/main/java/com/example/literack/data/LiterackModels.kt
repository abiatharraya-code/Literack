package com.example.literack.data

import androidx.compose.ui.graphics.Color

// --- Data Models (Mirroring App.tsx interfaces) ---

data class Book(
    val id: String,
    val userId: String,
    val judul: String,
    val penulis: String,
    val tahun: Int,
    val genre: String,
    val status: String,
    val createdAt: String
)

data class ReadingLog(
    val id: String,
    val userId: String,
    val bookId: String,
    val tanggalMulai: String,
    val tanggalSelesai: String,
    val catatan: String,
    val createdAt: String
)

data class UserSession(
    val accessToken: String,
    val userName: String
)

// --- Color/Theme (Mirroring Tailwind colors from globals.css) ---

// Primary/Accent: #5865F2 (Discord/Literack blue)
val DiscordPrimary = Color(0xFF5865F2)

// Backgrounds
val DiscordBackground = Color(0xFF2F3136)
val DiscordCard = Color(0xFF36393F)
val DiscordInput = Color(0xFF202225)

// Foreground/Text
val DiscordForeground = Color(0xFFDCDDDE)
val DiscordMuted = Color(0xFFB9BBBE)
val DiscordDestructive = Color(0xFFED4245)