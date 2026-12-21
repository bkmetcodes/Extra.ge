# CLAUDE.md

## Project

This is the Extra.ge mobile app for Android and iOS, written in Kotlin Multiplatform. Both platforms share one UI, built with Compose Multiplatform.

### Presentation

The presentation layer is built on the Model-View-Intent (MVI) architecture.

| Topic | Doc |
|---|---|
| Navigation | [docs/presentation/Navigation.md](docs/presentation/Navigation.md) |
| Typography | [docs/theme/ExtraTypography.md](docs/theme/ExtraTypography.md) |

### Data

| Topic | Doc |
|---|---|
| Networking | [docs/api/Networking.md](docs/api/Networking.md) |
| Back-end | [docs/api/Backend.md](docs/api/Backend.md) |

### Setup

| Topic | Doc |
|---|---|
| Dependency injection | [docs/architecture/Koin.md](docs/architecture/Koin.md) |
| Environments | [docs/architecture/Environments.md](docs/architecture/Environments.md) |

## TODO

- Configure environments. `Environments.md` describes the planned setup, but it is not configured in the build yet.
- Set up Ktor and OkHttp. See [Networking](docs/api/Networking.md).
- Set up Koin. See [Dependency injection](docs/architecture/Koin.md).
- Set up minification and shrinking on both platforms.
