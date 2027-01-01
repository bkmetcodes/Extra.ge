# Mercury API

**Base URL:** `https://mercury.${AppEnvironment.domain}`

The service handles search, offers, categories, sellers and brands.

## Endpoints

| Method | Path | Used by | Purpose |
|---|---|---|---|
| POST | [`/offers/gimme`](mercury/POST-offers-gimme.md) | TBD | The details of the offers with the given IDs |
| POST | [`/search/display-offer-ids`](mercury/POST-search-display-offer-ids.md) | TBD | The offer IDs of a brand, set or category section |
| POST | [`/search/ids`](mercury/POST-search-ids.md) | TBD | The offer IDs of a search, with their total count |
| GET | [`/search/suggest`](mercury/GET-search-suggest.md) | TBD | Up to ten search suggestions |
