# GET `/api/staticpages/static-page-description`

Part of the [Marketing API](../MarketingApi.md).

Returns the content of one static page, as HTML.

## Request

`GET https://marketing.${AppEnvironment.domain}/api/staticpages/static-page-description?url={url}`

| Query parameter | Type | Meaning |
|---|---|---|
| `url` | `String` | Slug of the static page, such as `about-us` or `FAQ`. Not case-sensitive |

No path parameters, no headers, no body, and no auth token: the endpoint is public.

## Response

The body is an HTML fragment sent as `text/plain; charset=utf-8`, not JSON.

```html
<h2><strong>…</strong></h2><p>&nbsp;</p><p>…<br>…</p><ul><li>…</li></ul><p><img src="https://…" width="640" height="269"></p>
```

- Text is in Georgian. Spaces are often `&nbsp;`.
- Elements seen: `p`, `strong`, `i`, `br`, `h2`, `h3`, `ul`, `li`, `a` and `img`.
- Attributes seen: `href` on `a`; `src`, `width` and `height` on `img`; `style="text-align: center;"`.
- `href` is an absolute URL, such as `https://extra.ge/static/privacy`, or a `mailto:` link.
- `img` loads from an external host, such as `https://i.ibb.co/…`.
- Pages range from under 1 KB to about 60 KB.

### Responses by `url`

| `url` | Status | Body |
|---|---|---|
| A known slug | 200 | The page HTML |
| An absolute URL, or a slug with no content, such as `katalog` | 200 | A placeholder, such as `<p>..</p>` or `<p>-</p>` |
| An unknown slug | 400 | `application/problem+json` error |
| Empty | 500 | Empty |

## Failure handling

`MarketingApi.getStaticPageDescription(url)` returns the body as a `String`, or `null` instead of throwing on an HTTP error, a network error or a timeout.

| Case | Result |
|---|---|
| `url` is blank | No request is made. No content |
| The call returns `null` | Error |
| The body is blank | No content |
| The body has no letters, no digits and no images, such as `<p>..</p>` or `<p>-</p>` | No content |
| A link or image has no `href` or `src`, or an unknown scheme | The link is not tappable, or the image is not shown |
| An element or attribute not listed above | Its text is shown, without its formatting |

Each case above is covered by a unit test.
