# Extra.ge app documentation

This folder describes what the Extra.ge KMP app does, screen by screen, before it is built. It is the source of truth for screens, backend calls and product behaviour. Code is written against these docs, and a change in behaviour starts with a change here.

## How we work

1. A screen or flow is described in its own doc and reviewed in a small PR.
2. Once the doc is agreed, the screen is built in a separate PR that implements only that doc.
3. Anything still undecided goes in the doc's **Open questions** section rather than being guessed in code.

## Contents

### Screens

| Screen | Doc | Status |
|---|---|---|
| Home | [screens/HomeScreen.md](screens/HomeScreen.md) | Draft |

### Theme

Shared look and feel: fonts and text styles. Component docs refer to styles by name and link here instead of defining them.

| Topic | Doc |
|---|---|
| Extra typography | [theme/ExtraTypography.md](theme/ExtraTypography.md) |

### Backend APIs

Each microservice gets an index doc in `api/` (`api/<Service>Api.md`) with its base URL and a table of endpoints. Each endpoint gets its own doc in `api/<service>/`, named after the HTTP method and full path (for example `api/marketing/GET-api-banners-ribbon.md`). It covers the request the app sends (path and query parameters, headers and body, when there are any), what the endpoint returns, limited to the fields the app reads, and its failure handling: how the network layer deals with HTTP, network and JSON errors and with missing or empty data, without crashing.

| Service | Doc | Endpoints documented |
|---|---|---|
| Marketing | [api/MarketingApi.md](api/MarketingApi.md) | Ribbon |

## Writing a screen doc

Each screen doc follows the same outline. Leave a section out if it doesn't apply.

1. **Overview:** what the screen is for and where it sits in the app.
2. **Entry points:** how the user gets here, the parameters it receives and whether login is required.
3. **Layout:** the screen from top to bottom. Georgian UI strings are written out exactly.
4. **Components:** the building blocks the screen is made of.
5. **States:** loading, content, empty, error and guest.
6. **User actions:** each action and what it leads to.
7. **API calls:** the endpoints that build the page and when they are called.
8. **Open questions:** anything not decided yet.

## Glossary

| Term | Meaning |
|---|---|
| Section | One block of the Home feed. The backend decides which sections appear and in what order. |
| Ribbon | A full-width coloured strip of text, shown first on Home when the backend returns it. Comes from the Marketing API. |
| Hero Banners | The main banner section on Home, shown after the Ribbon. |
| Delivery Address Selector | The header control that shows and changes where the user's order will be delivered. |
| Result | The screen that lists products for a search query. |
