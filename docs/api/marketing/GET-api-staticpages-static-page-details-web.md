# GET `/api/staticpages/static-page-details-web`

Part of the [Marketing API](../MarketingApi.md).

Returns the name and the HTML content of one static page.

## Request

`GET https://marketing.${AppEnvironment.domain}/api/staticpages/static-page-details-web?url={url}`

| Query parameter | Type | Meaning |
|---|---|---|
| `url` | `String` | Slug of the static page, such as `about-us` or `FAQ`. Not case-sensitive |

No path parameters, no headers, no body, and no auth token: the endpoint is public.

## Response

A JSON object, sent as `application/json; charset=utf-8`.

```json
{
  "name": "extra მარკეტფლეისი",
  "description": "<p><img src=\"https://i.ibb.co/…\" width=\"640\" height=\"269\"></p><p>&nbsp;</p>…"
}
```

| Field | Type | Meaning |
|---|---|---|
| `name` | `String` | Title of the page, in Georgian or English |
| `description` | `String` | Content of the page, as an HTML fragment |

- `description` is the same HTML that [`/api/staticpages/static-page-description`](GET-api-staticpages-static-page-description.md) returns for the same `url`. Its elements, attributes and links are described there.
- In the raw body, `<`, `>`, `"` and `&` inside `description` are escaped as `\u003C`, `\u003E`, `\u0022` and `\u0026`.
- Bodies range from under 100 bytes to about 70 KB.

### Responses by `url`

| `url` | Status | Body |
|---|---|---|
| A known slug | 200 | The page name and HTML |
| A slug with no content, such as `katalog` | 200 | The page name, with a placeholder `description` such as `<p>-</p>` |
| An absolute URL, or an unknown slug | 400 | `application/problem+json` error |
| Empty or missing | 500 | Empty |

## Failure handling

`MarketingApi.getStaticPageDetails(url)` returns the page, or `null` instead of throwing on an HTTP error, a network error, a timeout or a body that is not JSON.

| Case | Result |
|---|---|
| `url` is blank | No request is made. No content |
| The call returns `null` | Error |
| `name` is missing, `null` or blank | No title is shown |
| `description` is missing, `null` or blank | No content |
| `description` has no letters, no digits and no images, such as `<p>..</p>` or `<p>-</p>` | No content |
| An unknown field | Ignored |

The HTML in `description` is handled as described in [`/api/staticpages/static-page-description`](GET-api-staticpages-static-page-description.md#failure-handling).

Each case above is covered by a unit test.
