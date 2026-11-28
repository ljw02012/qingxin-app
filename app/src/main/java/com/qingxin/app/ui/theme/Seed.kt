package com.qingxin.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * 关闭莫奈动态取色时可手动选择的主题色（种子配色）。
 * 每套都有完整的浅色 / 深色 M3 配色。
 */
enum class ThemeSeed(val label: String, val swatch: Color) {
    GREEN("竹青", Color(0xFF2E6B52)),
    BLUE("海蓝", Color(0xFF1B5FAB)),
    PURPLE("靛紫", Color(0xFF6750A4)),
    ROSE("玫红", Color(0xFFB32651)),
    AMBER("琥珀", Color(0xFF7D5700)),
    TEAL("青碧", Color(0xFF00696C));

    val light: ColorScheme
        get() = when (this) {
            GREEN -> GreenLight
            BLUE -> BlueLight
            PURPLE -> PurpleLight
            ROSE -> RoseLight
            AMBER -> AmberLight
            TEAL -> TealLight
        }

    val dark: ColorScheme
        get() = when (this) {
            GREEN -> GreenDark
            BLUE -> BlueDark
            PURPLE -> PurpleDark
            ROSE -> RoseDark
            AMBER -> AmberDark
            TEAL -> TealDark
        }

    companion object {
        fun of(index: Int): ThemeSeed = entries.getOrElse(index) { GREEN }
    }
}

// ---------- 竹青（默认） ----------
private val GreenLight = lightColorScheme(
    primary = GreenPrimary,
    onPrimary = GreenOnPrimary,
    primaryContainer = GreenPrimaryContainer,
    onPrimaryContainer = GreenOnPrimaryContainer,
    secondary = GreenSecondary,
    secondaryContainer = GreenSecondaryContainer,
    onSecondaryContainer = GreenOnSecondaryContainer,
    tertiary = GreenTertiary,
    tertiaryContainer = GreenTertiaryContainer,
    onTertiaryContainer = GreenOnTertiaryContainer,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = LightOutline,
    error = LightError,
    onError = LightOnError,
    errorContainer = LightErrorContainer,
    onErrorContainer = LightOnErrorContainer,
)

private val GreenDark = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkSecondary,
    secondaryContainer = DarkSecondaryContainer,
    onSecondaryContainer = DarkOnSecondaryContainer,
    tertiary = DarkTertiary,
    tertiaryContainer = DarkTertiaryContainer,
    onTertiaryContainer = DarkOnTertiaryContainer,
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline,
    error = DarkError,
    onError = DarkOnError,
    errorContainer = DarkErrorContainer,
    onErrorContainer = DarkOnErrorContainer,
)

// ---------- 海蓝 ----------
private val BlueLight = lightColorScheme(
    primary = Color(0xFF1B5FAB),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD6E3FF),
    onPrimaryContainer = Color(0xFF001B3D),
    secondary = Color(0xFF545F71),
    secondaryContainer = Color(0xFFD8E3F8),
    onSecondaryContainer = Color(0xFF111C2B),
    tertiary = Color(0xFF6D5677),
    tertiaryContainer = Color(0xFFF5D9FF),
    onTertiaryContainer = Color(0xFF261432),
    background = Color(0xFFF9F9FF),
    onBackground = Color(0xFF1A1B20),
    surface = Color(0xFFF9F9FF),
    onSurface = Color(0xFF1A1B20),
    surfaceVariant = Color(0xFFE0E2EC),
    onSurfaceVariant = Color(0xFF44474E),
    outline = Color(0xFF74777F),
    error = LightError, onError = LightOnError,
    errorContainer = LightErrorContainer, onErrorContainer = LightOnErrorContainer,
)

private val BlueDark = darkColorScheme(
    primary = Color(0xFFA9C7FF),
    onPrimary = Color(0xFF002F65),
    primaryContainer = Color(0xFF00458F),
    onPrimaryContainer = Color(0xFFD6E3FF),
    secondary = Color(0xFFBCC7DB),
    secondaryContainer = Color(0xFF3C4657),
    onSecondaryContainer = Color(0xFFD8E3F8),
    tertiary = Color(0xFFD9BDE4),
    tertiaryContainer = Color(0xFF523F5C),
    onTertiaryContainer = Color(0xFFF5D9FF),
    background = Color(0xFF111318),
    onBackground = Color(0xFFE2E2E9),
    surface = Color(0xFF111318),
    onSurface = Color(0xFFE2E2E9),
    surfaceVariant = Color(0xFF44474E),
    onSurfaceVariant = Color(0xFFC4C6D0),
    outline = Color(0xFF8E9099),
    error = DarkError, onError = DarkOnError,
    errorContainer = DarkErrorContainer, onErrorContainer = DarkOnErrorContainer,
)

// ---------- 靛紫 ----------
private val PurpleLight = lightColorScheme(
    primary = Color(0xFF6750A4),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFEADDFF),
    onPrimaryContainer = Color(0xFF21005D),
    secondary = Color(0xFF625B71),
    secondaryContainer = Color(0xFFE8DEF8),
    onSecondaryContainer = Color(0xFF1D192B),
    tertiary = Color(0xFF7D5260),
    tertiaryContainer = Color(0xFFFFD8E4),
    onTertiaryContainer = Color(0xFF31111D),
    background = Color(0xFFFEF7FF),
    onBackground = Color(0xFF1D1B20),
    surface = Color(0xFFFEF7FF),
    onSurface = Color(0xFF1D1B20),
    surfaceVariant = Color(0xFFE7E0EC),
    onSurfaceVariant = Color(0xFF49454F),
    outline = Color(0xFF79747E),
    error = LightError, onError = LightOnError,
    errorContainer = LightErrorContainer, onErrorContainer = LightOnErrorContainer,
)

private val PurpleDark = darkColorScheme(
    primary = Color(0xFFD0BCFF),
    onPrimary = Color(0xFF381E72),
    primaryContainer = Color(0xFF4F378B),
    onPrimaryContainer = Color(0xFFEADDFF),
    secondary = Color(0xFFCCC2DC),
    secondaryContainer = Color(0xFF4A4458),
    onSecondaryContainer = Color(0xFFE8DEF8),
    tertiary = Color(0xFFEFB8C8),
    tertiaryContainer = Color(0xFF633B48),
    onTertiaryContainer = Color(0xFFFFD8E4),
    background = Color(0xFF141218),
    onBackground = Color(0xFFE6E0E9),
    surface = Color(0xFF141218),
    onSurface = Color(0xFFE6E0E9),
    surfaceVariant = Color(0xFF49454F),
    onSurfaceVariant = Color(0xFFCAC4D0),
    outline = Color(0xFF938F99),
    error = DarkError, onError = DarkOnError,
    errorContainer = DarkErrorContainer, onErrorContainer = DarkOnErrorContainer,
)

// ---------- 玫红 ----------
private val RoseLight = lightColorScheme(
    primary = Color(0xFFB32651),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFFD9E0),
    onPrimaryContainer = Color(0xFF3E0018),
    secondary = Color(0xFF75565C),
    secondaryContainer = Color(0xFFFFD9E0),
    onSecondaryContainer = Color(0xFF2C151A),
    tertiary = Color(0xFF7C5635),
    tertiaryContainer = Color(0xFFFFDCC0),
    onTertiaryContainer = Color(0xFF2E1500),
    background = Color(0xFFFFF8F8),
    onBackground = Color(0xFF22191B),
    surface = Color(0xFFFFF8F8),
    onSurface = Color(0xFF22191B),
    surfaceVariant = Color(0xFFF2DDE1),
    onSurfaceVariant = Color(0xFF524346),
    outline = Color(0xFF847376),
    error = LightError, onError = LightOnError,
    errorContainer = LightErrorContainer, onErrorContainer = LightOnErrorContainer,
)

private val RoseDark = darkColorScheme(
    primary = Color(0xFFFFB1C3),
    onPrimary = Color(0xFF5E0028),
    primaryContainer = Color(0xFF8C1D45),
    onPrimaryContainer = Color(0xFFFFD9E0),
    secondary = Color(0xFFE4BDC4),
    secondaryContainer = Color(0xFF5C3F44),
    onSecondaryContainer = Color(0xFFFFD9E0),
    tertiary = Color(0xFFECBFA0),
    tertiaryContainer = Color(0xFF5F4122),
    onTertiaryContainer = Color(0xFFFFDCC0),
    background = Color(0xFF1A1113),
    onBackground = Color(0xFFF0DEE1),
    surface = Color(0xFF1A1113),
    onSurface = Color(0xFFF0DEE1),
    surfaceVariant = Color(0xFF524346),
    onSurfaceVariant = Color(0xFFD7C1C5),
    outline = Color(0xFFA08C90),
    error = DarkError, onError = DarkOnError,
    errorContainer = DarkErrorContainer, onErrorContainer = DarkOnErrorContainer,
)

// ---------- 琥珀 ----------
private val AmberLight = lightColorScheme(
    primary = Color(0xFF7D5700),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFFDEA6),
    onPrimaryContainer = Color(0xFF281900),
    secondary = Color(0xFF6F5D40),
    secondaryContainer = Color(0xFFFAE1BA),
    onSecondaryContainer = Color(0xFF251A04),
    tertiary = Color(0xFF52643F),
    tertiaryContainer = Color(0xFFD5E8B7),
    onTertiaryContainer = Color(0xFF111F03),
    background = Color(0xFFFFF8F2),
    onBackground = Color(0xFF201B12),
    surface = Color(0xFFFFF8F2),
    onSurface = Color(0xFF201B12),
    surfaceVariant = Color(0xFFF0E1CC),
    onSurfaceVariant = Color(0xFF504531),
    outline = Color(0xFF827561),
    error = LightError, onError = LightOnError,
    errorContainer = LightErrorContainer, onErrorContainer = LightOnErrorContainer,
)

private val AmberDark = darkColorScheme(
    primary = Color(0xFFF7BD48),
    onPrimary = Color(0xFF422C00),
    primaryContainer = Color(0xFF5F4100),
    onPrimaryContainer = Color(0xFFFFDEA6),
    secondary = Color(0xFFDCC5A1),
    secondaryContainer = Color(0xFF57452A),
    onSecondaryContainer = Color(0xFFFAE1BA),
    tertiary = Color(0xFFBACDA3),
    tertiaryContainer = Color(0xFF3A4C2A),
    onTertiaryContainer = Color(0xFFD5E8B7),
    background = Color(0xFF181207),
    onBackground = Color(0xFFEDE0CF),
    surface = Color(0xFF181207),
    onSurface = Color(0xFFEDE0CF),
    surfaceVariant = Color(0xFF504531),
    onSurfaceVariant = Color(0xFFD4C5AF),
    outline = Color(0xFF9D8F7B),
    error = DarkError, onError = DarkOnError,
    errorContainer = DarkErrorContainer, onErrorContainer = DarkOnErrorContainer,
)

// ---------- 青碧 ----------
private val TealLight = lightColorScheme(
    primary = Color(0xFF00696C),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF6FF6FA),
    onPrimaryContainer = Color(0xFF002020),
    secondary = Color(0xFF4A6364),
    secondaryContainer = Color(0xFFCCE8E8),
    onSecondaryContainer = Color(0xFF051F20),
    tertiary = Color(0xFF4B607C),
    tertiaryContainer = Color(0xFFD3E4FF),
    onTertiaryContainer = Color(0xFF041C35),
    background = Color(0xFFF5FBFB),
    onBackground = Color(0xFF171D1D),
    surface = Color(0xFFF5FBFB),
    onSurface = Color(0xFF171D1D),
    surfaceVariant = Color(0xFFDAE4E4),
    onSurfaceVariant = Color(0xFF3F4949),
    outline = Color(0xFF6F7979),
    error = LightError, onError = LightOnError,
    errorContainer = LightErrorContainer, onErrorContainer = LightOnErrorContainer,
)

private val TealDark = darkColorScheme(
    primary = Color(0xFF4CDADD),
    onPrimary = Color(0xFF003738),
    primaryContainer = Color(0xFF004F51),
    onPrimaryContainer = Color(0xFF6FF6FA),
    secondary = Color(0xFFB0CCCD),
    secondaryContainer = Color(0xFF314B4C),
    onSecondaryContainer = Color(0xFFCCE8E8),
    tertiary = Color(0xFFB3C8E4),
    tertiaryContainer = Color(0xFF334761),
    onTertiaryContainer = Color(0xFFD3E4FF),
    background = Color(0xFF0E1414),
    onBackground = Color(0xFFDEE4E4),
    surface = Color(0xFF0E1414),
    onSurface = Color(0xFFDEE4E4),
    surfaceVariant = Color(0xFF3F4949),
    onSurfaceVariant = Color(0xFFBEC8C8),
    outline = Color(0xFF899393),
    error = DarkError, onError = DarkOnError,
    errorContainer = DarkErrorContainer, onErrorContainer = DarkOnErrorContainer,
)
