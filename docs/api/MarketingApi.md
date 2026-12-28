# Marketing API

**Base URL:** `https://marketing.${AppEnvironment.domain}`

## Endpoints

| Method | Path | Used by | Purpose |
|---|---|---|---|
| GET | [`/api/banners/ribbon`](marketing/GET-api-banners-ribbon.md) | [RibbonUIComponent](../components/RibbonUIComponent.md) | The Ribbon text and background colour |
| GET | [`/api/banners/details`](marketing/GET-api-banners-details.md) | TBD | The banners of one banner place |
| GET | [`/api/banners/bannerplaces`](marketing/GET-api-banners-bannerplaces.md) | TBD | All banner places, each with its banners |
| GET | [`/api/section/sections`](marketing/GET-api-section-sections.md) | [HomeScreen](../screens/HomeScreen.md#dynamic-sections) | The dynamic sections of Home |
| GET | [`/api/staticpages/static-pages-and-groups`](marketing/GET-api-staticpages-static-pages-and-groups.md) | TBD | The help groups, each with its static pages |
| GET | [`/api/staticpages/static-page-description`](marketing/GET-api-staticpages-static-page-description.md) | TBD | The HTML content of one static page |
| GET | [`/api/staticpages/static-page-details-web`](marketing/GET-api-staticpages-static-page-details-web.md) | TBD | The name and HTML content of one static page |
| GET | [`/api/popups`](marketing/GET-api-popups.md) | TBD | The active popups of one popup type |
| POST | [`/api/googlesheets/appendrow`](marketing/POST-api-googlesheets-appendrow.md) | TBD | Sends a request to become a seller |
