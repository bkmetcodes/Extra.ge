package beka.codes.extra.core.designsystem.component

import kotlin.test.Test
import kotlin.test.assertEquals

class PriceFormatTest {

    @Test
    fun formatsLariAndTetri() {
        assertEquals("1234.50 ₾", formatGel(123_450))
        assertEquals("0.05 ₾", formatGel(5))
        assertEquals("0.00 ₾", formatGel(0))
    }

    @Test
    fun formatsNegativeAmounts() {
        assertEquals("-0.05 ₾", formatGel(-5))
        assertEquals("-12.30 ₾", formatGel(-1_230))
    }

    @Test
    fun extremeValuesDoNotOverflow() {
        assertEquals("-92233720368547758.08 ₾", formatGel(Long.MIN_VALUE))
    }

    @Test
    fun discountIsRoundedToTheNearestPercent() {
        assertEquals(28, discountPercent(priceTetri = 35_900, oldPriceTetri = 49_900))
        assertEquals(50, discountPercent(priceTetri = 50, oldPriceTetri = 100))
        assertEquals(1, discountPercent(priceTetri = 995, oldPriceTetri = 1_000)) // 0.5% rounds up
    }

    @Test
    fun noDiscountForInvalidPrices() {
        assertEquals(0, discountPercent(priceTetri = 100, oldPriceTetri = 100))
        assertEquals(0, discountPercent(priceTetri = 200, oldPriceTetri = 100))
        assertEquals(0, discountPercent(priceTetri = 0, oldPriceTetri = 0))
    }
}
