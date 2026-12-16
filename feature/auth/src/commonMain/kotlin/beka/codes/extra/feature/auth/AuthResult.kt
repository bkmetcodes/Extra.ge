package beka.codes.extra.feature.auth

/** What the Auth flow hands back to whoever opened it. */
sealed interface AuthResult {
    data object LoggedIn : AuthResult
    data object Cancelled : AuthResult
}
