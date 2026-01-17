package id.antasari.p7modernui_230104040127

import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.biometric.BiometricPrompt
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import kotlinx.coroutines.launch

// Import Komponen Kustom dari package UI Anda
import id.antasari.p7modernui_230104040127.ui.components.*
import id.antasari.p7modernui_230104040127.ui.theme.P7ModernUiTheme

class MainActivity : FragmentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // State Navigasi Antar Layar
            var currentScreen by remember { mutableStateOf("login") }
            var userNameSession by remember { mutableStateOf("User 27") }

            P7ModernUiTheme(darkTheme = viewModel.isDarkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    when (currentScreen) {
                        "login" -> LoginContent(
                            onLoginClick = { currentScreen = "dashboard" },
                            onRegisterClick = { currentScreen = "register" },
                            onBiometricClick = { showBiometricPrompt() }
                        )
                        "register" -> RegisterContent(
                            onBackToLogin = { currentScreen = "login" },
                            onRegisterSuccess = { currentScreen = "dashboard" }
                        )
                        "dashboard" -> HomeScreen(
                            userName = userNameSession,
                            onNavigateToSettings = { currentScreen = "settings" },
                            onNavigateToSecurityDetails = { currentScreen = "security_details" },
                            onLogout = { currentScreen = "login" }
                        )
                        "security_details" -> SecurityDetailsScreen(
                            onBackClick = { currentScreen = "dashboard" }
                        )
                        "settings" -> MainContent(
                            viewModel = viewModel,
                            onCheckBiometric = { showBiometricPrompt() },
                            onBack = { currentScreen = "dashboard" }
                        )
                    }
                }
            }
        }
    }

    // Fungsi untuk memicu prompt sidik jari / wajah
    private fun showBiometricPrompt() {
        val executor = ContextCompat.getMainExecutor(this)
        val biometricPrompt = BiometricPrompt(this, executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)
                    Toast.makeText(applicationContext, "Autentikasi Berhasil!", Toast.LENGTH_SHORT).show()
                }
                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    super.onAuthenticationError(errorCode, errString)
                    Toast.makeText(applicationContext, "Gagal: $errString", Toast.LENGTH_SHORT).show()
                }
            })

        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Verifikasi Identitas")
            .setSubtitle("NIM: 230104040127")
            .setNegativeButtonText("Batal")
            .build()

        biometricPrompt.authenticate(promptInfo)
    }
}

// --- LAYAR LOGIN ---
@Composable
fun LoginContent(onLoginClick: () -> Unit, onRegisterClick: () -> Unit, onBiometricClick: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Default.Shield, null, modifier = Modifier.size(100.dp), tint = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "SecureAuth", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(text = "Sign in to continue", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.height(40.dp))

        AppTextField(value = email, onValueChange = { email = it }, label = "Email Address", leadingIcon = Icons.Default.Email)
        Spacer(modifier = Modifier.height(16.dp))
        AppTextField(
            value = password, onValueChange = { password = it }, label = "Password",
            leadingIcon = Icons.Default.Lock, visualTransformation = PasswordVisualTransformation()
        )
        Spacer(modifier = Modifier.height(24.dp))
        AppButton(text = "Sign In", onClick = onLoginClick)

        Spacer(modifier = Modifier.height(32.dp))
        IconButton(onClick = onBiometricClick, modifier = Modifier.size(72.dp)) {
            Icon(Icons.Default.Fingerprint, "Biometric", modifier = Modifier.size(56.dp), tint = MaterialTheme.colorScheme.primary)
        }
        Spacer(modifier = Modifier.height(32.dp))
        AppButton(text = "Create Account", onClick = onRegisterClick, isOutlined = true)
    }
}

// --- LAYAR REGISTER ---
@Composable
fun RegisterContent(onBackToLogin: () -> Unit, onRegisterSuccess: () -> Unit) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState())) {
        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "Create account", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(32.dp))
        AppTextField(value = fullName, onValueChange = { fullName = it }, label = "Full Name", leadingIcon = Icons.Default.Person)
        Spacer(modifier = Modifier.height(16.dp))
        AppTextField(value = email, onValueChange = { email = it }, label = "Email Address", leadingIcon = Icons.Default.Email)
        Spacer(modifier = Modifier.height(16.dp))
        AppTextField(value = password, onValueChange = { password = it }, label = "Password", leadingIcon = Icons.Default.Lock, visualTransformation = PasswordVisualTransformation())

        Spacer(modifier = Modifier.height(32.dp))
        AppButton(text = "Register Now", onClick = onRegisterSuccess)
        TextButton(onClick = onBackToLogin, modifier = Modifier.fillMaxWidth()) {
            Text("Already have an account? Sign In")
        }
    }
}

// --- LAYAR SETTINGS (MODERN BROWN UPDATE) ---
@Composable
fun MainContent(viewModel: MainViewModel, onCheckBiometric: () -> Unit, onBack: () -> Unit) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var userName by remember { mutableStateOf("") }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            AppTopBar(
                title = "Settings - 230104040127",
                onInfoClick = { scope.launch { snackbarHostState.showSnackbar("Profil disimpan") } }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 20.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Navigasi Kembali
            TextButton(onClick = onBack, modifier = Modifier.padding(vertical = 8.dp)) {
                Icon(Icons.Default.ArrowBack, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Back to Dashboard", fontWeight = FontWeight.Medium)
            }

            ProfileHeader(nim = "230104040127")

            Spacer(modifier = Modifier.height(24.dp))
            SectionHeader(title = "Data Mahasiswa")
            AppTextField(value = userName, onValueChange = { userName = it }, label = "Nama Lengkap", leadingIcon = Icons.Default.Badge)

            Spacer(modifier = Modifier.height(24.dp))
            SectionHeader(title = "Konfigurasi Sistem")

            // GRUP 1: Tampilan (Appearance)
            SettingsGroupCard(title = "Appearance", icon = Icons.Default.Palette) {
                SettingItem(
                    title = if (viewModel.isDarkMode) "Mode Gelap" else "Mode Terang",
                    subtitle = "Tema cokelat yang nyaman di mata",
                    icon = if (viewModel.isDarkMode) Icons.Default.DarkMode else Icons.Default.LightMode,
                    checked = viewModel.isDarkMode,
                    showDivider = false, // Hanya satu item, tidak butuh garis
                    onCheckedChange = { viewModel.toggleTheme() }
                )
            }

            // GRUP 2: Keamanan (Account & Security)
            // Di sini kita gunakan showDivider = true untuk item pertama
            SettingsGroupCard(title = "Account & Security", icon = Icons.Default.Security) {
                SettingItem(
                    title = "App Lock",
                    subtitle = "Proteksi Biometrik saat masuk",
                    icon = Icons.Default.Fingerprint,
                    checked = viewModel.isAppLockEnabled,
                    showDivider = true, // MEMUNCULKAN GARIS PEMISAH
                    onCheckedChange = {
                        viewModel.toggleAppLock()
                        if (it) onCheckBiometric()
                    }
                )
                SettingItem(
                    title = "Two-Step Verification",
                    subtitle = "Keamanan ekstra untuk akun Anda",
                    icon = Icons.Default.VerifiedUser,
                    checked = true,
                    showDivider = false, // Item terakhir tidak butuh garis
                    onCheckedChange = { }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Action Buttons
            AppButton(
                text = "RESET PENGATURAN",
                onClick = {
                    viewModel.isAppLockEnabled = false
                    scope.launch { snackbarHostState.showSnackbar("Pengaturan Berhasil Direset") }
                },
                isOutlined = true,
                containerColor = MaterialTheme.colorScheme.error
            )

            Spacer(modifier = Modifier.height(12.dp))

            AppButton(
                text = "TES SENSOR BIOMETRIK",
                onClick = onCheckBiometric,
                icon = Icons.Default.Fingerprint
            )

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun RequirementRow(text: String, isMet: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
        Icon(Icons.Default.CheckCircle, null, modifier = Modifier.size(16.dp), tint = if (isMet) Color(0xFF4CAF50) else Color.Gray)
        Spacer(modifier = Modifier.width(8.dp))
        Text(text, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}