# Mercury API

**Base URL:** `https://mercury.${AppEnvironment.domain}`

The service handles search, offers, categories, sellers and brands.

## Endpoints

| Method | Path | Used by | Purpose |
|---|---|---|---|
| POST | [`/offers/gimme`](mercury/POST-offers-gimme.md) | TBD | The details of the offers with the given IDs |
| POST | [`/search/display-offer-ids`](mercury/POST-search-display-offer-ids.md) | TBD | The offer IDs of a brand, set or category section |
| POST | [`/search/ids`](mercury/POST-search-ids.md) | TBD | The offer IDs of a search, with their total count |
| POST | [`/search/filters`](mercury/POST-search-filters.md) | TBD | The filters available for a search |
| GET | [`/search/suggest`](mercury/GET-search-suggest.md) | TBD | Up to ten search suggestions |
| GET | [`/categories/new/{identifier}`](mercury/GET-categories-new-identifier.md) | TBD | One category with its subcategories |
| GET | [`/search/breadcrumbs`](mercury/GET-search-breadcrumbs.md) | TBD | The breadcrumbs of one category |
| GET | [`/search/search/history`](mercury/GET-search-search-history.md) | TBD | The user's search history |
| DELETE | [`/search/search/history/{id}/delete`](mercury/DELETE-search-search-history-id-delete.md) | TBD | Removes one entry from the search history |
| POST | [`/search/brands`](mercury/POST-search-brands.md) | TBD | The brands, filtered by name or search text |
| POST | [`/search/search/history/clear`](mercury/POST-search-search-history-clear.md) | TBD | Clears the search history |
| POST | [`/search/sellers`](mercury/POST-search-sellers.md) | TBD | The sellers, filtered by name, category or search text |
