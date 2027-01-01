# Mercury API

**Base URL:** `https://mercury.${AppEnvironment.domain}`

The service handles search, offers, categories, sellers and brands.

## Endpoints

| Method | Path | Used by | Purpose |
|---|---|---|---|
| POST | [`/offers/gimme`](mercury/POST-offers-gimme.md) | TBD | The details of the offers with the given IDs |

- None of the endpoints was called while writing these docs: the CDN blocks requests that do not come from the app. The fields come from the old app's models.
