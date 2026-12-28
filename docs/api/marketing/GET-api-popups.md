# GET `/api/popups`

Part of the [Marketing API](../MarketingApi.md).

Returns the active popups of one popup type.

## Request

`GET https://marketing.${AppEnvironment.domain}/api/popups?type={type}`

| Query parameter | Type | Meaning |
|---|---|---|
| `type` | `Int` | Popup type: `1` daily, `2` by session, `3` on the success page. The app sends `3` |

No path parameters, no headers, no body, and no auth token: the endpoint is public.

## Response

A JSON object, sent as `application/json; charset=utf-8`.

```jsonc
{
  "data": [
    {
      "id": 12,                  // Int?
      "type": 3,                 // Int?
      "form": 1,                 // Int?
      "url": "https://…",        // String?
      "link": "https://…",       // String?
      "milliseconds": 5000       // Long?
    }
  ]
}
```

| Field | Type | Meaning |
|---|---|---|
| `data` | `List?` | The popups. Empty when none is active |
| `id` | `Int?` | ID of the popup |
| `type` | `Int?` | Popup type, as in the `type` query parameter |
| `form` | `Int?` | TBD |
| `url` | `String?` | TBD |
| `link` | `String?` | TBD |
| `milliseconds` | `Long?` | TBD |

- On both environments, every `type` returned `{"data":[]}` at the time of writing. The item fields come from the old app's model, not from a live response.

### Responses by `type`

| `type` | Status | Body |
|---|---|---|
| `1`, `2` or `3` | 200 | `{"data":[…]}` |
| Missing | 200 | `{"data":[…]}` |
| Any other number, such as `-1`, `0` or `4` | 400 | `application/problem+json` error |
| Empty or not a number | 400 | `application/problem+json` error |

## Failure handling

`MarketingApi.getPopUps(type)` returns the popups, or `null` instead of throwing on an HTTP error, a network error, a timeout or a body that is not JSON.

| Case | Result |
|---|---|
| The call returns `null` | No popup |
| `data` is missing, `null` or empty | No popup |
| An item is `null` | The item is skipped |
| `id`, `type`, `form`, `url`, `link` or `milliseconds` is missing or `null` | TBD |
| An unknown field | Ignored |

A failed request is not retried and shows no error to the user.

Each case above is covered by a unit test.
