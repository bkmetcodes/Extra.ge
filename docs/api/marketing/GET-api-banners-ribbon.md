# GET `/api/banners/ribbon`

Part of the [Marketing API](../MarketingApi.md).

Returns the Ribbon: its text and background colour. Used by the [Ribbon](../../components/RibbonUIComponent.md) component.

## Response

```jsonc
{
  "data": {
    "banners": [
      {
        "bannerDescription": "…", // String?: Ribbon text
        "ribbonColor": "6B2CF5"   // String?: Ribbon background colour, hex without "#"
      }
    ]
  }
}
```

| Field               | Type      | Meaning                                   |
|---------------------|-----------|-------------------------------------------|
| `bannerDescription` | `String?` | Ribbon text                               |
| `ribbonColor`       | `String?` | Ribbon background colour, hex without `#` |

## Failure handling

It is not known what the endpoint returns when there is no active ribbon, so every case must be handled without crashing. In all of the following cases the network layer returns no Ribbon (`null`) instead of throwing, and the rest of Home loads as normal:

- `data` is null or missing
- `banners` is null, missing or empty, or its first item is null
- `bannerDescription` is null or blank
- an HTTP error (404, 5xx…), a network error or a timeout
- a body that is not valid JSON or has an unexpected shape (wrong types, extra or missing fields)

`ribbonColor` is passed on as it is, even when null or invalid. The [Ribbon](../../components/RibbonUIComponent.md#composable) component validates it and falls back to the brand purple.

A failed request is not retried and shows no error to the user.
