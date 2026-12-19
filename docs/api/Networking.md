# Networking

## Libraries

| Library | Source set |
|---|---|
| Ktor client | `commonMain` |
| Ktor content negotiation with kotlinx.serialization JSON | `commonMain` |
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
| Logging | Full requests and responses, staging builds only |

