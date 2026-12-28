# GET `/api/staticpages/static-pages-and-groups`

Part of the [Marketing API](../MarketingApi.md).

Returns the help groups, each with its static pages.

## Request

`GET https://marketing.${AppEnvironment.domain}/api/staticpages/static-pages-and-groups`

No path or query parameters, no headers, no body, and no auth token: the endpoint is public.

## Response

The body is a JSON array, not wrapped in `data`.

```jsonc
[
  {
    "id": 1,                     // Int?
    "name": "…",                 // String?
    "sortIndex": 1,              // Int?
    "staticPages": [
      {
        "id": 1,                 // Int?
        "name": "…",             // String?
        "sortIndex": 1,          // Int?
        "url": "about-us"        // String?
      }
    ]
  }
]
```

Any field can be null or missing.

### Help group

The fields of each item in the array:

| Field | Type | Meaning |
|---|---|---|
| `id` | `Int?` | ID of the group |
| `name` | `String?` | Name of the group, in Georgian |
| `sortIndex` | `Int?` | Position of the group. Not contiguous |
| `staticPages` | `List<StaticPage?>?` | The [static pages](#static-page) of the group |

### Static page

The fields of each item in `staticPages`:

| Field | Type | Meaning |
|---|---|---|
| `id` | `Int?` | ID of the page |
| `name` | `String?` | Name of the page, in Georgian |
| `sortIndex` | `Int?` | Position of the page in its group. Not contiguous, and not unique |
| `url` | `String?` | Target of the page: either the slug of a static page on the Extra.ge website, such as `about-us` or `FAQ`, or an absolute URL, such as `https://extra.ge/catalog/{slug}/{id}` or `https://extra.ge/blog/` |

- Groups and pages are shown in the order they are returned.

## Failure handling

`MarketingApi.getHelpGroups()` returns `List<HelpGroupDto?>`, or `null` instead of throwing on an HTTP error, a network error, a timeout or malformed JSON.

| Case | Result |
|---|---|
| The call returns `null` | No help groups |
| The array is empty | No help groups |
| A group is null, or its `name` is null or blank | The group is skipped |
| `staticPages` is null, missing or empty | The group is skipped |
| A page is null, or its `name` or `url` is null or blank | The page is skipped |
| Every page of a group is skipped | The group is skipped |
| Any other field is null or missing | Passed on as `null` |

Each case above is covered by a unit test.
