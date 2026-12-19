# Extra typography

The app uses its own Georgian font family instead of the system font. All text styles are defined once here and are used by name (`style = semiBold14`).

## Fonts

> **TODO:** The font files are not in the project yet.
> 1. Copy `georgian_regular`, `georgian_medium`, `georgian_semi_bold` and `georgian_bold` from the Android app's `res/font/` into `shared/src/commonMain/composeResources/font/`, keeping their file names.
> 2. Check that the file names and weights in the table below match the copied files, and fix this doc if they don't.
> 3. Remove this TODO.

Font files go in `shared/src/commonMain/composeResources/font/`. Compose resources generate a `Res.font.<file name>` accessor for each file in `extra.ge.shared.generated.resources`.

| File | Weight |
|---|---|
| `georgian_regular` | `FontWeight.Normal` (400) |
| `georgian_medium` | `FontWeight.Medium` (500) |
| `georgian_semi_bold` | `FontWeight.SemiBold` (600) |
| `georgian_bold` | `FontWeight.Bold` (700) |

The four files are combined into one font family, with each file declared at its real weight:

```kotlin
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import extra.ge.shared.generated.resources.Res
import extra.ge.shared.generated.resources.georgian_bold
import extra.ge.shared.generated.resources.georgian_medium
import extra.ge.shared.generated.resources.georgian_regular
import extra.ge.shared.generated.resources.georgian_semi_bold
import org.jetbrains.compose.resources.Font

val ExtraFontFamily: FontFamily
    @Composable get() = FontFamily(
        Font(Res.font.georgian_regular, weight = FontWeight.Normal),
        Font(Res.font.georgian_medium, weight = FontWeight.Medium),
        Font(Res.font.georgian_semi_bold, weight = FontWeight.SemiBold),
        Font(Res.font.georgian_bold, weight = FontWeight.Bold),
    )
```

## Text styles

Each style is named `<weight><size>` and is only a font size plus a weight from `ExtraFontFamily`. Every weight has a style for every whole size from 10 to 64 sp, 220 styles in total:

| Weight | `fontWeight` | Styles |
|---|---|---|
| `regular` | `FontWeight.Normal` | `regular10` … `regular64` |
| `medium` | `FontWeight.Medium` | `medium10` … `medium64` |
| `semiBold` | `FontWeight.SemiBold` | `semiBold10` … `semiBold64` |
| `bold` | `FontWeight.Bold` | `bold10` … `bold64` |

Every style follows the same pattern, for example:

```kotlin
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val semiBold14: TextStyle
    @Composable get() = TextStyle(
        fontFamily = ExtraFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
    )
```

