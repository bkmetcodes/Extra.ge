# POST `/search/filters`

Part of the [Mercury API](../MercuryApi.md).

Returns the filters available for a search: sellers, attributes, the price range and categories.

## Request

**Auth:** TBD

`POST https://mercury.${AppEnvironment.domain}/search/filters`

The body is a [search request](SearchRequest.md).

## Response

```jsonc
{
  "sellers": [
    {
      "id": 1,              // Int?
      "name": "…",          // String?
      "slug": "…",          // String?
      "count": 12           // Int?
    }
  ],
  "attributes": [
    {
      "attributeId": "…",   // String?
      "code": "…",          // String?
      "displayName": "…",   // String?
      "values": [
        {
          "value": "…",     // String?
          "count": 5        // Int?
        }
      ]
    }
  ],
  "minPrice": 1.0,          // Double?
  "maxPrice": 999.0,        // Double?
  "categories": {
    "name": "…",            // String?
    "items": [
      {
        "id": 1,            // Int?
        "label": "…",       // String?
        "slug": "…",        // String?
        "count": 30,        // Int?
        "isSelected": false, // Boolean?
        "isLastNode": false, // Boolean?
        "isFirstNode": true, // Boolean?
        "parentId": 0       // Int?
      }
    ]
  }
}
```

| Field | Type | Meaning |
|---|---|---|
| `sellers` | `List?` | The [sellers](#seller) with matching offers |
| `attributes` | `List?` | The [attributes](#attribute) to filter by |
| `minPrice` | `Double?` | Lowest price of the matching offers |
| `maxPrice` | `Double?` | Highest price of the matching offers |
| `categories` | `Object?` | The [categories](#categories) with matching offers |

### Seller

| Field | Type | Meaning |
|---|---|---|
| `id` | `Int?` | ID of the seller. Sent in `sellerIds` of the [search request](SearchRequest.md) |
| `name` | `String?` | Name of the seller |
| `slug` | `String?` | Slug of the seller |
| `count` | `Int?` | Number of matching offers of the seller |

### Attribute

| Field | Type | Meaning |
|---|---|---|
| `attributeId` | `String?` | ID of the attribute |
| `code` | `String?` | Code of the attribute. The key in `attributes` of the [search request](SearchRequest.md) |
| `displayName` | `String?` | Name of the attribute |
| `values` | `List?` | The values of the attribute |
| `values[].value` | `String?` | The value. Sent in the list of `attributes` of the [search request](SearchRequest.md) |
| `values[].count` | `Int?` | Number of matching offers with the value |

### Categories

| Field | Type | Meaning |
|---|---|---|
| `name` | `String?` | Title of the category filter |
| `items` | `List?` | The categories, as a flat list |
| `items[].id` | `Int?` | ID of the category. Sent in `categoryId` |
| `items[].label` | `String?` | Name of the category |
| `items[].slug` | `String?` | Slug of the category. Sent in `categorySlug` |
| `items[].count` | `Int?` | Number of matching offers in the category |
| `items[].isSelected` | `Boolean?` | Whether the category is the one in the request |
| `items[].isLastNode` | `Boolean?` | Whether the category has no subcategories |
| `items[].isFirstNode` | `Boolean?` | TBD: whether the category is a top-level category |
| `items[].parentId` | `Int?` | ID of the parent category |

## Failure handling

`MercuryApi.getFilters(request)` returns the response, or `null` instead of throwing on an HTTP error, a network error, a timeout or malformed JSON.

| Case | Result |
|---|---|
| The call returns `null` | No filters |
| `sellers`, `attributes` or `categories.items` is null, missing or empty | That filter is hidden |
| A seller is null, or has no `id` or `name` | The seller is skipped |
| An attribute is null, has no `code` or `displayName`, or has no values | The attribute is skipped |
| A value is null, or its `value` is null or blank | The value is skipped |
| A category is null, or has no `id` or `label` | The category is skipped |
| `minPrice` or `maxPrice` is null, or `minPrice` is greater than `maxPrice` | The price filter has no range |
| `count` is null | No count is shown |
| `isSelected`, `isLastNode` or `isFirstNode` is null | `false` |
| Any other field is null or missing | Passed on as `null` |

Each case above is covered by a unit test.
