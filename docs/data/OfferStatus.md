# Offer status

`OfferStatus` tells whether an offer is in stock. The backend sends it as a number:

| Value | `OfferStatus` |
|---|---|
| `1` | `IN_STOCK` |
| `2` | `OUT_OF_STOCK` |
| Anything else, or `null` | `null`: treated as in stock |

```kotlin
enum class OfferStatus(val code: Int) {
    IN_STOCK(1),
    OUT_OF_STOCK(2);

    companion object {
        fun fromCode(code: Int?): OfferStatus? = entries.find { it.code == code }
    }
}
```

The response classes read the value as an `Int?`, and the mappers convert it with `fromCode`. An unknown value therefore gives `null` instead of failing the whole response.
