# GET `/search/suggest`

Part of the [Mercury API](../MercuryApi.md).

Returns up to ten search suggestions for a search text.

## Request

**Auth:** TBD

`GET https://mercury.${AppEnvironment.domain}/search/suggest?searchText={searchText}`

| Query parameter | Type | Meaning |
|---|---|---|
| `searchText` | `String` | The text the user has typed so far |

No path parameters and no body.

## Response

A JSON array of strings.

```jsonc
["iphone 15", "iphone 15 pro"] // [String]
```

Each item is one suggestion, in the order to show.

## Failure handling

`MercuryApi.getTopTenSuggestions(searchText)` returns the suggestions, or `null` instead of throwing on an HTTP error, a network error, a timeout or malformed JSON.

| Case | Result |
|---|---|
| The call returns `null` | No suggestions |
| The array is empty | No suggestions |
| An item is null or blank | The item is skipped |

Each case above is covered by a unit test.
