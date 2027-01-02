# GET `/categories/new/{identifier}`

Part of the [Mercury API](../MercuryApi.md).

Returns one category with its subcategories.

## Request

**Auth:** TBD

`GET https://mercury.${AppEnvironment.domain}/categories/new/{identifier}`

| Path parameter | Type | Meaning |
|---|---|---|
| `identifier` | `Int` | ID of the category |

No query parameters and no body.

## Response

```jsonc
{
  "data": {
    "id": 1,                              // Int?
    "parentId": 0,                        // Int?
    "parentCategoryOriginalSlug": "…",    // String?
    "caption": "…",                       // String?
    "slug": "…",                          // String?
    "originalSlug": "…",                  // String?
    "iconFileUrl": "https://…",           // String?
    "iconFileName": "….svg",              // String?
    "isLastNode": false,                  // Boolean?
    "sortIndex": 1,                       // Int?
    "subCategories": [ /* categories */ ] // List?
  }
}
```

### Category

The fields of `data`, and of each item in `subCategories`:

| Field | Type | Meaning |
|---|---|---|
| `id` | `Int?` | ID of the category |
| `parentId` | `Int?` | ID of the parent category. TBD: value for a top-level category |
| `parentCategoryOriginalSlug` | `String?` | `originalSlug` of the parent category |
| `caption` | `String?` | Name of the category |
| `slug` | `String?` | Slug of the category |
| `originalSlug` | `String?` | TBD: how it differs from `slug` |
| `iconFileUrl` | `String?` | URL of the category icon |
| `iconFileName` | `String?` | File name of the category icon |
| `isLastNode` | `Boolean?` | Whether the category has no subcategories |
| `sortIndex` | `Int?` | Position of the category among its siblings |
| `subCategories` | `List?` | The subcategories, with the same fields. Nested to any depth |

## Failure handling

`MercuryApi.getCategoryByIdentifier(id)` returns the response, or `null` instead of throwing on an HTTP error, a network error, a timeout or malformed JSON.

| Case | Result |
|---|---|
| The call returns `null` | No category |
| `data` is null or missing | No category |
| A category or subcategory is null, or has no `id` or `caption` | It is skipped, with its subcategories |
| `subCategories` is null or missing | No subcategories |
| `isLastNode` is null | `true` when there are no subcategories, otherwise `false` |
| Any other field is null or missing | Passed on as `null` |

Each case above is covered by a unit test.
