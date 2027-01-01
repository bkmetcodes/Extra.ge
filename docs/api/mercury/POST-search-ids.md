# POST `/search/ids`

Part of the [Mercury API](../MercuryApi.md).

Returns one page of the offer IDs that match a search, with the total number of matches. The details of the offers come from [`/offers/gimme`](POST-offers-gimme.md).

## Request

**Auth:** TBD

`POST https://mercury.${AppEnvironment.domain}/search/ids`

The body is a [search request](SearchRequest.md).

## Response

```jsonc
{
  "ids": [1, 2],       // [Int]?
  "totalCount": 120    // Int?
}
```

| Field | Type | Meaning |
|---|---|---|
| `ids` | `[Int]?` | The offer IDs on the page, in the order to show |
| `totalCount` | `Int?` | The number of matching offers on all pages |

## Failure handling

`MercuryApi.searchIds(request)` returns the response, or `null` instead of throwing on an HTTP error, a network error, a timeout or malformed JSON.

| Case | Result |
|---|---|
| The call returns `null` | The search failed |
| `ids` is null, missing or empty | No offers on the page |
| An ID is null | The ID is skipped |
| `totalCount` is null | The number of IDs on the pages loaded so far |

Each case above is covered by a unit test.
