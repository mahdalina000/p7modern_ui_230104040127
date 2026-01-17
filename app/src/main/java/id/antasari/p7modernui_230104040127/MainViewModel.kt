package id.antasari.p7modernui_230104040127

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    // State untuk mengontrol Dark Mode (Coklat Tua) atau Light Mode (Coklat Muda)
    var isDarkMode by mutableStateOf(false)

    // State untuk Biometrik sesuai checklist modul hal 147
    var isAppLockEnabled by mutableStateOf(false)

    fun toggleTheme() {
        isDarkMode = !isDarkMode
    }

    fun toggleAppLock() {
        isAppLockEnabled = !isAppLockEnabled
    }
}