package com.qingxin.app.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

// M3 Expressive：更圆润、更有张力的形状
val QingXinShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(36.dp),
)

/**
 * 应用主题。
 * @param dynamicColor 莫奈动态取色（Material You，Android 12+ 生效）
 * @param seed 关闭莫奈取色时使用的手动主题色（Settings 里可选）
 */
@Composable
fun QingXinTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    seed: ThemeSeed = ThemeSeed.GREEN,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        darkTheme -> seed.dark
        else -> seed.light
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = QingXinTypography,
        shapes = QingXinShapes,
        content = content,
    )
}
