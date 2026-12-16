package beka.codes.extra.core.domain.session

data class AuthTokens(
    val accessToken: String,
    val refreshToken: String?,
)
