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

/**
 * Current price, an optional crossed-out old price and a red `-N%` badge, as on extra.ge.
 *
 * Amounts are whole tetri (1 ₾ = 100 tetri), never `Double`: no rounding errors, and no `NaN`
 * that could crash formatting. Convert API values to tetri when mapping DTOs.
 */
@Composable
fun PriceText(
    priceTetri: Long,
    modifier: Modifier = Modifier,
    oldPriceTetri: Long? = null,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(
            text = formatGel(priceTetri),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )
        if (oldPriceTetri != null && oldPriceTetri > priceTetri && priceTetri >= 0) {
            Text(
                text = formatGel(oldPriceTetri),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textDecoration = TextDecoration.LineThrough,
            )
            DiscountBadge(percent = discountPercent(priceTetri, oldPriceTetri))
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

/** Rounded to the nearest percent; 0 if [oldPriceTetri] is not a positive amount above [priceTetri]. */
fun discountPercent(priceTetri: Long, oldPriceTetri: Long): Int {
    if (oldPriceTetri <= 0 || priceTetri >= oldPriceTetri) return 0
    val saved = oldPriceTetri - priceTetri
    // Integer rounding: (saved * 100 + old / 2) / old, done in steps that cannot overflow for real prices.
    return ((saved * 100 + oldPriceTetri / 2) / oldPriceTetri).toInt()
}

/** `123450` → `1234.50 ₾`, `-5` → `-0.05 ₾`. */
fun formatGel(amountTetri: Long): String {
    val sign = if (amountTetri < 0) "-" else ""
    // Long.MIN_VALUE has no positive counterpart, so work with the magnitude of each part separately.
    val lari = (amountTetri / 100).let { if (it < 0) -it else it }
    val tetri = (amountTetri % 100).let { if (it < 0) -it else it }
    return "$sign$lari.${tetri.toString().padStart(2, '0')} ₾"
}

@Preview
@Composable
private fun PriceTextPreview() {
    ExtraTheme { PriceText(priceTetri = 35_900, oldPriceTetri = 49_900) }
}
