# POST `/search/search/history/clear`

Part of the [Mercury API](../MercuryApi.md).

Removes every entry from the user's search history.

## Request

**Auth:** [bearer token](../Networking.md#authentication). TBD: confirm

`POST https://mercury.${AppEnvironment.domain}/search/search/history/clear`

No parameters and no body.

## Response

The response body is not read.

## Failure handling

`MercuryApi.clearSearchHistory()` throws on an HTTP error, a network error or a timeout.

A failed request is not retried.
