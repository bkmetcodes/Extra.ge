package beka.codes.extra.core.network

/**
 * The backend microservices. Each one has its own host, so each gets its own HttpClient
 * (inject it with `get(named(ExtraService.X))`).
 *
 * TODO: the services and base URLs are placeholders until the real ones are documented in CLAUDE.md.
 */
enum class ExtraService(val baseUrl: String) {
    CATALOG("https://catalog.todo.invalid/"),
    AUTH("https://auth.todo.invalid/"),
    BASKET("https://basket.todo.invalid/"),
    ORDERS("https://orders.todo.invalid/"),
}
