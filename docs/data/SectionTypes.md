# Section types

Enums that describe a dynamic section and its boxes. The backend sends each one as a number.

The response classes read the values as `Int?`, and the mappers convert them with `fromCode`. A `null` or unknown value gives `null` instead of failing the whole response.

## BoxType

The layout of a section.

| Value | `BoxType` |
|---|---|
| `1` | `FOUR_PRODUCT_BOX_WITH_COLOR` |
| `2` | `MINI_SIX_PRODUCT_BOX` |
| `3` | `STANDARD_SLIDER` |
| `4` | `WIDE_RECOMMENDATION` |
| `5` | `FOUR_PRODUCT_BOX` |
| `6` | `COMBO_BOX` |
| `7` | `BANNERS_SECTION` |

## ComboBoxType

The layout of a box inside a `COMBO_BOX` section.

| Value | `ComboBoxType` |
|---|---|
| `1` | `PRODUCT_HIGHLIGHT_BOX` |
| `2` | `FOUR_PRODUCT_BOX` |

## ProductSource

Where the products come from.

| Value | `ProductSource` |
|---|---|
| `1` | `BRAND` |
| `2` | `SET` |
| `3` | `CATEGORY` |

## ProductProvider

| Value | `ProductProvider` |
|---|---|
| `1` | `EXTRA` |
