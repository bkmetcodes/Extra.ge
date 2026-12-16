package beka.codes.extra.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import beka.codes.extra.core.designsystem.theme.ExtraColors
import beka.codes.extra.core.designsystem.theme.ExtraTheme
import androidx.compose.ui.tooling.preview.Preview
import kotlin.math.roundToInt

/** Current price, an optional crossed-out old price and a red `-N%` badge, as on extra.ge. */
@Composable
fun PriceText(
    price: Double,
    modifier: Modifier = Modifier,
    oldPrice: Double? = null,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(
            text = formatGel(price),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )
        if (oldPrice != null && oldPrice > price) {
            Text(
                text = formatGel(oldPrice),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textDecoration = TextDecoration.LineThrough,
            )
            DiscountBadge(percent = discountPercent(price, oldPrice))
        }
    }
}

@Composable
fun DiscountBadge(percent: Int, modifier: Modifier = Modifier) {
    Text(
        text = "-$percent%",
        modifier = modifier
            .background(ExtraColors.DiscountRed, MaterialTheme.shapes.extraSmall)
            .padding(horizontal = 6.dp, vertical = 2.dp),
        color = ExtraColors.White,
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.Bold,
    )
}

fun discountPercent(price: Double, oldPrice: Double): Int =
    (((oldPrice - price) / oldPrice) * 100).roundToInt()

/** `1234.5` → `1234.50 ₾`. */
fun formatGel(amount: Double): String {
    val tetri = (amount * 100).roundToInt()
    val lari = tetri / 100
    val rest = (tetri % 100).toString().padStart(2, '0')
    return "$lari.$rest ₾"
}

@Preview
@Composable
private fun PriceTextPreview() {
    ExtraTheme { PriceText(price = 359.0, oldPrice = 499.0) }
}
