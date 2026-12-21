# Ribbon UI component

## Overview

A full-width coloured strip of centred text, such as a short announcement.

The Ribbon is display-only: it is not tappable. It has no loading state or skeleton: until there is text to show, nothing is drawn.

**Used on:** [HomeScreen](../screens/HomeScreen.md#ribbon), as the first item of the content.

## Data

`RibbonUIData`, built from [`GET /api/banners/ribbon`](../api/marketing/GET-api-banners-ribbon.md):

| Field | Type | From |
|---|---|---|
| `text` | `String` | `bannerDescription` |
| `colorHex` | `String?` | `ribbonColor` |

## Composable

`RibbonUIComponent` takes the raw `bannerDescription` and `ribbonColor` values, both nullable, and can't crash on any input:

- If `text` is null or blank, nothing is drawn.
- `colorHex` is checked before it is parsed, so no parse exception can be thrown. A null, blank or malformed value falls back to the brand purple.
- The text wraps onto as many lines as it needs. There is no `maxLines` and no ellipsis: the text's length is up to whoever configures the Ribbon on the server, and the app shows all of it.
- `modifier` is applied only to the outer `Box`.

```kotlin
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import beka.codes.extra.theme.semiBold14

private val RibbonFallbackColor = Color(0xFF6B2CF5)

@Composable
fun RibbonUIComponent(
    text: String?,
    colorHex: String?,
    modifier: Modifier = Modifier,
) {
    if (text.isNullOrBlank()) return

    val backgroundColor = remember(colorHex) { parseRibbonColor(colorHex) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(backgroundColor)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = semiBold14,
            color = Color.White,
            textAlign = TextAlign.Center,
        )
    }
}

/**
 * Parses "RRGGBB" or "#RRGGBB". Returns [RibbonFallbackColor] for anything else.
 * Never throws.
 */
internal fun parseRibbonColor(hex: String?): Color {
    val digits = hex?.trim()?.removePrefix("#") ?: return RibbonFallbackColor
    if (digits.length != 6 || !digits.all { it.isHexDigit() }) return RibbonFallbackColor
    val rgb = digits.toLongOrNull(radix = 16) ?: return RibbonFallbackColor
    return Color(0xFF000000 or rgb)
}

private fun Char.isHexDigit(): Boolean =
    this in '0'..'9' || this in 'a'..'f' || this in 'A'..'F'
```

Notes:

- Everything here is in `commonMain`. Android's `toColorInt()` is not used, because it is Android-only and throws on bad input.
- The hex digits are checked by hand before `toLongOrNull` is called, because `toLongOrNull` also accepts a leading `+` or `-` (`"-12345"` is 6 characters long).
- `0xFF000000 or rgb` adds full opacity, so the colour is never transparent.
- Both `contentAlignment` and `textAlign` are needed. `contentAlignment` centres a single short line, because the `Text` is only as wide as its content. When the text wraps, the `Text` fills the full width, so only `textAlign` keeps the lines centred.
- Text style: [`semiBold14`](../theme/ExtraTypography.md#text-styles).
- Bad input is rejected by checks, not caught with `try/catch`. Compose has no error boundary: a composable call can't be wrapped in `try/catch`, so the only way to keep rendering safe is to make sure nothing in it can throw.
- `parseRibbonColor` is `internal`, not `private`, so that it can be unit tested from `commonTest`.
- Scope: this covers the UI layer only. Network, HTTP and JSON errors are handled in the network layer (see [failure handling](../api/marketing/GET-api-banners-ribbon.md#failure-handling)). In every such case the composable receives `null` text and draws nothing.

### Tests

`parseRibbonColor` must return the expected colour, and never throw, for each of these inputs:

| Input | Result |
|---|---|
| `"FF0000"` | Red |
| `"#FF0000"` | Red |
| `"ff0000"` | Red (lowercase accepted) |
| `"  FF0000  "` | Red (surrounding whitespace ignored) |
| `null` | Fallback purple |
| `""`, `"   "` | Fallback purple |
| `"#"` | Fallback purple |
| `"F00"` (3 digits) | Fallback purple |
| `"80FF0000"` (8 digits) | Fallback purple |
| `"GG0000"` (not hex) | Fallback purple |
| `"-12345"`, `"+12345"` (sign) | Fallback purple |
| `"##FF0000"` | Fallback purple |

`RibbonUIComponent` must render as follows:

| `text` | `colorHex` | Result |
|---|---|---|
| `null`, `""`, `"   "` | Any | Nothing is drawn |
| Non-blank | Valid hex | Drawn with that colour |
| Non-blank | `null` or malformed | Drawn with the fallback purple |
