# DELETE `/search/search/history/{id}/delete`

Part of the [Mercury API](../MercuryApi.md).

Removes one entry from the user's search history.

## Request

**Auth:** [bearer token](../Networking.md#authentication). TBD: confirm

`DELETE https://mercury.${AppEnvironment.domain}/search/search/history/{id}/delete`

| Path parameter | Type | Meaning |
|---|---|---|
| `id` | `Int` | `id` of the entry, from [`GET /search/search/history`](GET-search-search-history.md) |

No query parameters and no body.

- The endpoint is not called for an entry without an `id`.

## Response

The response body is not read.

## Failure handling

`MercuryApi.deleteSearchHistoryElement(id)` throws on an HTTP error, a network error or a timeout.

A failed request is not retried.
