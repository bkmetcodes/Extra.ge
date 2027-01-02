# GET `/search/breadcrumbs`

Part of the [Mercury API](../MercuryApi.md).

Returns the breadcrumbs of one category: the path from the top-level category down to it.

## Request

**Auth:** TBD

`GET https://mercury.${AppEnvironment.domain}/search/breadcrumbs?id={id}`

| Query parameter | Type | Meaning |
|---|---|---|
| `id` | `Int` | ID of the category |

No path parameters and no body.

## Response

A JSON array.

```jsonc
[
  {
    "id": 1,               // Int?
    "parentId": 0,         // Int?
    "caption": "…",        // String?
    "title": "…",          // String?
    "slug": "…",           // String?
    "originalSlug": "…"    // String?
  }
]
```

| Field | Type | Meaning |
|---|---|---|
| `id` | `Int?` | ID of the category |
| `parentId` | `Int?` | ID of the parent category |
| `caption` | `String?` | Name of the category |
| `title` | `String?` | TBD: how it differs from `caption` |
| `slug` | `String?` | Slug of the category |
| `originalSlug` | `String?` | TBD: how it differs from `slug` |

- TBD: whether the array starts at the top-level category or at the requested one.

## Failure handling

`MercuryApi.getBreadcrumbs(id)` returns the breadcrumbs, or `null` instead of throwing on an HTTP error, a network error, a timeout or malformed JSON.

| Case | Result |
|---|---|
| The call returns `null` | No breadcrumbs |
| The array is empty | No breadcrumbs |
| A breadcrumb is null, or has no `id`, or both its `caption` and `title` are null or blank | The breadcrumb is skipped |
| Any other field is null or missing | Passed on as `null` |

Each case above is covered by a unit test.
