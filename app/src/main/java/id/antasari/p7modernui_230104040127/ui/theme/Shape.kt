package id.antasari.p7modernui_230104040127.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val AppShapes = Shapes(
    // Sudut untuk komponen kecil (misal: Tooltip atau TextField)
    small = RoundedCornerShape(8.dp),

    // Sudut untuk komponen sedang (misal: Card atau Button)
    medium = RoundedCornerShape(16.dp),

    // Sudut untuk komponen besar (misal: Modal Bottom Sheet)
    large = RoundedCornerShape(24.dp)
)