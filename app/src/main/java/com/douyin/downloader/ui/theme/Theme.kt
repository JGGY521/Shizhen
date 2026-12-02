package com.douyin.downloader.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Light = lightColorScheme(
    primary = Color(0xFF161616),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFECEAE7),
    onPrimaryContainer = Color(0xFF161616),
    background = Color(0xFFF9F8F6),
    onBackground = Color(0xFF161616),
    surface = Color(0xFFF9F8F6),
    onSurface = Color(0xFF161616),
    surfaceContainer = Color(0xFFEFEEEB),
    surfaceContainerHigh = Color(0xFFE9E7E4),
    surfaceVariant = Color(0xFFECEAE7),
    onSurfaceVariant = Color(0xFF5D5B58),
    outline = Color(0xFF797671),
    outlineVariant = Color(0xFFD9D6D0),
)

private val Dark = darkColorScheme(
    primary = Color(0xFFF3F2EF),
    onPrimary = Color(0xFF121212),
    primaryContainer = Color(0xFF313130),
    onPrimaryContainer = Color(0xFFF3F2EF),
    background = Color(0xFF141414),
    onBackground = Color(0xFFF3F2EF),
    surface = Color(0xFF141414),
    onSurface = Color(0xFFF3F2EF),
    surfaceContainer = Color(0xFF222222),
    surfaceContainerHigh = Color(0xFF292929),
    surfaceVariant = Color(0xFF2C2B2A),
    onSurfaceVariant = Color(0xFFB7B5B1),
    outline = Color(0xFF8D8B86),
    outlineVariant = Color(0xFF3A3937),
)

private val Type = Typography(
    displaySmall = TextStyle(fontSize = 38.sp, lineHeight = 48.sp, fontWeight = FontWeight.Medium),
    headlineSmall = TextStyle(fontSize = 25.sp, lineHeight = 34.sp, fontWeight = FontWeight.SemiBold),
    titleMedium = TextStyle(fontSize = 17.sp, lineHeight = 24.sp, fontWeight = FontWeight.Medium),
    labelLarge = TextStyle(fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium),
)

@Composable
fun ShizhenTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) Dark else Light,
        typography = Type,
        shapes = Shapes(
            extraSmall = RoundedCornerShape(4.dp),
            small = RoundedCornerShape(6.dp),
            medium = RoundedCornerShape(8.dp),
            large = RoundedCornerShape(12.dp),
            extraLarge = RoundedCornerShape(16.dp),
        ),
        content = content,
    )
}
