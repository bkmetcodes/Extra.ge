package beka.codes.extra.core.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = ExtraColors.Purple,
    onPrimary = ExtraColors.White,
    primaryContainer = ExtraColors.PurpleContainer,
    onPrimaryContainer = ExtraColors.OnPurpleContainer,
    background = ExtraColors.Background,
    onBackground = ExtraColors.TextPrimary,
    surface = ExtraColors.White,
    onSurface = ExtraColors.TextPrimary,
    surfaceVariant = ExtraColors.SurfaceVariant,
    onSurfaceVariant = ExtraColors.TextSecondary,
    outline = ExtraColors.Border,
    outlineVariant = ExtraColors.Border,
    error = ExtraColors.DiscountRed,
)

private val ExtraShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

/** The web app has no dark mode, so neither do we (yet). */
@Composable
fun ExtraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        shapes = ExtraShapes,
        content = content,
    )
}
