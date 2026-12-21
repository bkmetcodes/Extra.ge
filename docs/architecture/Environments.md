# Environments

The app is built for one of two environments: staging or production. The environment sets the backend domain, the app name and the app ID.

| | Staging | Production |
|---|---|---|
| Backend domain | `staging.extra.ge` | `extra.ge` |
| App name | Extra.ge Staging | Extra.ge |
| App ID suffix | `.staging` | none |

Both builds can be installed side by side on the same device.

## Shared code

`AppEnvironment` (`beka.codes.extra.config`) is an enum with two entries, `Staging` and `Production`. Each one holds its backend domain.

The platform shell passes the environment to shared code once at startup, through `initKoin(environment)` (see [Dependency injection](Koin.md)). Shared code gets `AppEnvironment` from Koin.

## Android

`androidApp` has one flavor dimension, `environment`:

| Flavor | Environment |
|---|---|
| `staging` | `AppEnvironment.Staging` |
| `production` | `AppEnvironment.Production` |

Combined with the build types, this gives four variants: `stagingDebug`, `stagingRelease`, `productionDebug` and `productionRelease`. `BuildConfig.ENVIRONMENT` holds the variant's `AppEnvironment`.

## iOS

| Build configuration | Environment | Kotlin framework |
|---|---|---|
| `Debug-Staging` | Staging | debug |
| `Release-Staging` | Staging | release |
| `Debug-Production` | Production | debug |
| `Release-Production` | Production | release |

| Scheme | Run | Archive |
|---|---|---|
| `Extra.ge Staging` | `Debug-Staging` | `Release-Staging` |
| `Extra.ge` | `Debug-Production` | `Release-Production` |

The settings that differ per environment live in `iosApp/Configuration/Staging.xcconfig` and `Production.xcconfig`, which both include the common `Config.xcconfig`. Staging builds define the `STAGING` Swift compilation condition, which `iOSApp` checks to choose the environment.
