# Networking

## Libraries

| Library | Source set |
|---|---|
| Ktor client | `commonMain` |
| Ktor content negotiation with kotlinx.serialization JSON | `commonMain` |
| Ktor auth | `commonMain` |
| Ktor logging | `commonMain` |
| Ktor OkHttp engine | `androidMain` |
| Ktor Darwin engine | `iosMain` |
| Ktor mock engine | `commonTest` |

## HTTP client

The app has a single `HttpClient`, provided by Koin. It is set up as follows:

| Setting | Value |
|---|---|
| Non-2xx responses | Treated as failures |
| JSON | Unknown keys are ignored |
| Connect timeout | 10 s |
| Socket timeout | 10 s |
| Request timeout | 30 s |
| Logging, staging | Full requests and responses, including the `Authorization` header |
| Logging, production | None |

## Authentication

Endpoints are either public or need a logged-in user. An endpoint that needs a logged-in user gets the access token in a header:

`Authorization: Bearer <access token>`

- Each API doc says whether its endpoints need the token. The token is never sent to public endpoints.
- The token of the current session is always used, so after a logout or a new login the previous user's token is never sent.

| Case | Result |
|---|---|
| The backend answers 401 | The access token is refreshed and the request is sent again, once |
| Several requests get 401 at the same time | The token is refreshed once for all of them |
| The backend rejects the refresh token | The user is logged out, and the request fails |
| The refresh fails for another reason, such as no internet | The user stays logged in, and the request fails |

> **TODO:** Document the token refresh endpoint and where the tokens are stored.
