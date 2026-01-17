package id.antasari.p7modernui_230104040127.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

/**
 * Komponen Button kustom yang fleksibel.
 * Bisa menjadi Filled Button (Utama) atau Outlined Button (Sekunder).
 */
@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    isOutlined: Boolean = false, // Jika true, akan jadi OutlinedButton
    containerColor: androidx.compose.ui.graphics.Color? = null
) {
    if (isOutlined) {
        OutlinedButton(
            onClick = onClick,
            modifier = modifier.fillMaxWidth().height(52.dp),
            shape = MaterialTheme.shapes.medium,
            colors = if (containerColor != null) ButtonDefaults.outlinedButtonColors(contentColor = containerColor)
            else ButtonDefaults.outlinedButtonColors()
        ) {
            ButtonContent(text, icon)
        }
    } else {
        Button(
            onClick = onClick,
            modifier = modifier.fillMaxWidth().height(52.dp),
            shape = MaterialTheme.shapes.medium,
            colors = if (containerColor != null) ButtonDefaults.buttonColors(containerColor = containerColor)
            else ButtonDefaults.buttonColors()
        ) {
            ButtonContent(text, icon)
        }
    }
}

@Composable
private fun ButtonContent(text: String, icon: ImageVector?) {
    if (icon != null) {
        Icon(imageVector = icon, contentDescription = null)
        Spacer(modifier = Modifier.width(8.dp))
    }
    Text(text = text, style = MaterialTheme.typography.labelLarge)
}