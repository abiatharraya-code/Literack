package com.example.literack.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.gotrue.GoTrue
import io.github.jan.supabase.gotrue.gotrue
import io.github.jan.supabase.gotrue.providers.await
import io.github.jan.supabase.postgrest.Postgrest
import kotlinx.coroutines.launch

// Placeholder Supabase info (needs actual values)
// Based on App.tsx, these are required for initialization
const val SUPABASE_URL = "https://your-project-id.supabase.co"
const val SUPABASE_ANON_KEY = "your-public-anon-key"
const val SERVER_URL = "https://your-project-id.supabase.co/functions/v1/make-server-2096a4ee"

// State for Auth Screens
data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val isLoggedIn: Boolean = false,
    val userName: String = ""
)

class AuthViewModel : ViewModel() {
    var uiState by mutableStateOf(AuthUiState())
        private set

    private val supabase = createSupabaseClient(
        supabaseUrl = SUPABASE_URL,
        supabaseKey = SUPABASE_ANON_KEY
    ) {
        install(GoTrue)
        install(Postgrest)
    }

    init {
        // Initial session check
        checkSession()
    }

    // --- Session Handling ---

    private fun checkSession() = viewModelScope.launch {
        try {
            val session = supabase.gotrue.currentSessionOrNull()
            if (session != null) {
                val userName = session.user?.userMetadata?.get("name") as? String ?: session.user?.email ?: "User"
                uiState = uiState.copy(
                    isLoggedIn = true,
                    userName = userName
                )
            }
        } catch (e: Exception) {
            uiState = uiState.copy(error = e.message)
        }
    }

    fun handleLogout() = viewModelScope.launch {
        try {
            supabase.gotrue.signOut()
            uiState = AuthUiState() // Reset state
        } catch (e: Exception) {
            uiState = uiState.copy(error = e.message)
        }
    }

    // --- Login ---

    fun handleLogin(email: String, password: String, onSuccess: () -> Unit) = viewModelScope.launch {
        uiState = uiState.copy(isLoading = true, error = null)
        try {
            // Supabase client call for sign-in (mirrors App.tsx logic)
            val session = supabase.gotrue.signInWith(io.github.jan.supabase.gotrue.providers.builtin.Email) {
                this.email = email
                this.password = password
            }.await()

            val user = session.user
            val userName = user?.userMetadata?.get("name") as? String ?: user?.email ?: "User"

            uiState = uiState.copy(
                isLoggedIn = true,
                userName = userName,
                isLoading = false
            )
            onSuccess()
        } catch (e: Exception) {
            uiState = uiState.copy(
                error = e.message ?: "Login gagal. Silakan coba lagi.",
                isLoading = false
            )
        }
    }

    // --- Register ---

    fun handleRegister(name: String, email: String, password: String, onSuccess: () -> Unit) = viewModelScope.launch {
        uiState = uiState.copy(isLoading = true, error = null)
        try {
            // Note: Registration is handled via the Supabase Function in App.tsx.
            // We replicate the API call here, but use the GoTrue client for the auto-login step.

            // 1. Call the Supabase Edge Function for signup (mirrors App.tsx fetch)
            // This part requires a separate HTTP client (like Ktor Client) for the function call.
            // For simplicity and dependency reduction in this example, we'll use the native Supabase GoTrue signUp for now,
            // which usually handles user creation and setting metadata if configured.

            val session = supabase.gotrue.signUpWith(io.github.jan.supabase.gotrue.providers.builtin.Email) {
                this.email = email
                this.password = password
                this.data["name"] = name // Set metadata
            }.session

            if (session != null) {
                // If successful, auto-login state update
                handleLogin(email, password, onSuccess)
            } else {
                uiState = uiState.copy(
                    error = "Pendaftaran berhasil, tetapi sesi tidak ditemukan. Silakan login.",
                    isLoading = false
                )
            }
        } catch (e: Exception) {
            uiState = uiState.copy(
                error = e.message ?: "Pendaftaran gagal. Silakan coba lagi.",
                isLoading = false
            )
        }
    }
}