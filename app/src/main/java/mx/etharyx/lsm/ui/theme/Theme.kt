
package mx.etharyx.lsm.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object EtharyxColors {
    val actionGreen = Color(0xFF096B5A)
    val petroleum = Color(0xFF102D2B)
    val mint = Color(0xFF62DFC3)
    val ivory = Color(0xFFF7F8F2)
    val amber = Color(0xFFF4BD55)
    val amberContainer = Color(0xFFFFEED8)
    val onAmberContainer = Color(0xFF422D00)
    val mintContainer = Color(0xFFE8F3EE)
    val secondaryText = Color(0xFF3F4946)
    val outline = Color(0xFF6F7976)
    val outlineVariant = Color(0xFFBEC9C4)
    val white = Color(0xFFFFFFFF)
}

private val etharyxLightColorScheme =
    lightColorScheme(
        primary = EtharyxColors.actionGreen,
        onPrimary = EtharyxColors.white,
        primaryContainer = Color(0xFFB7FFEC),
        onPrimaryContainer = Color(0xFF00201A),
        secondary = EtharyxColors.petroleum,
        onSecondary = EtharyxColors.ivory,
        surface = EtharyxColors.ivory,
        onSurface = EtharyxColors.petroleum,
        onSurfaceVariant = EtharyxColors.secondaryText,
        surfaceVariant = EtharyxColors.mintContainer,
        outline = EtharyxColors.outline,
        outlineVariant = EtharyxColors.outlineVariant,
        error = Color(0xFFBA1A1A),
    )

@Composable
fun EtharyxLsmTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = etharyxLightColorScheme, content = content)
}
