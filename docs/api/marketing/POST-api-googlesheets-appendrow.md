# POST `/api/googlesheets/appendrow`

Part of the [Marketing API](../MarketingApi.md).

Sends a request to become a seller. The back-end appends it as a row to a Google Sheet.

## Request

**Auth:** TBD

`POST https://marketing.${AppEnvironment.domain}/api/googlesheets/appendrow`

```jsonc
{
  "contactPerson": "…",   // String
  "phoneNumber": "…",     // String
  "companyName": "…",     // String?
  "categories": ["…"]     // [String]?
}
```

| Field | Type | Meaning |
|---|---|---|
| `contactPerson` | `String` | Name of the person to contact |
| `phoneNumber` | `String` | Phone number of the contact person |
| `companyName` | `String?` | Name of the company. `null` when not given |
| `categories` | `[String]?` | The categories the seller wants to sell in. `null` when none is chosen. TBD: names or codes |

- The endpoint was not called while writing this doc, because each call adds a row to the live sheet. The fields come from the old app's model.

## Response

The response body is not read.

## Failure handling

`MarketingApi.sendNewSellerRequest(request)` throws on an HTTP error, a network error or a timeout.

A failed request is not retried.
