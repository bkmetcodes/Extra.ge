# GET `/search/search/history`

Part of the [Mercury API](../MercuryApi.md).

Returns the user's search history.

## Request

**Auth:** [bearer token](../Networking.md#authentication). TBD: confirm

`GET https://mercury.${AppEnvironment.domain}/search/search/history`

No parameters and no body.

## Response

A JSON array.

```jsonc
[
  {
    "id": 1,             // Int?
    "searchText": "…"    // String?
  }
]
```

| Field | Type | Meaning |
|---|---|---|
| `id` | `Int?` | ID of the entry. Used by [`DELETE /search/search/history/{id}/delete`](DELETE-search-search-history-id-delete.md) |
| `searchText` | `String?` | The text the user searched for |

- TBD: the order of the entries, and the most entries returned.

## Failure handling

`MercuryApi.getSearchHistory()` returns the entries, or `null` instead of throwing on an HTTP error, a network error, a timeout or malformed JSON.

| Case | Result |
|---|---|
| The call returns `null` | No history |
| The array is empty | No history |
| An entry is null, or has no `id`, or its `searchText` is null or blank | The entry is skipped |

Each case above is covered by a unit test.
