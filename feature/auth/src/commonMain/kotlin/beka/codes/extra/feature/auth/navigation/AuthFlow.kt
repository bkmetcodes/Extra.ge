package beka.codes.extra.feature.auth.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import beka.codes.extra.core.navigation.AuthFlowRoute
import beka.codes.extra.core.navigation.LoginRoute
import beka.codes.extra.core.navigation.NavSavedStateConfiguration
import beka.codes.extra.core.navigation.OtpRoute
import beka.codes.extra.feature.auth.AuthResult
import beka.codes.extra.feature.auth.presentation.login.LoginRoot
import beka.codes.extra.feature.auth.presentation.otp.OtpRoot

/** Registers the Auth flow on the root back stack. [onFinished] should pop [AuthFlowRoute]. */
fun EntryProviderScope<NavKey>.authFlowEntry(onFinished: (AuthResult) -> Unit) {
    entry<AuthFlowRoute> { AuthFlow(onFinished) }
}

/**
 * Replaces the old AuthorizationActivity: a full-screen flow with its own back stack
 * (Login → OTP, with Registration and the rest to come).
 */
@Composable
fun AuthFlow(onFinished: (AuthResult) -> Unit) {
    val backStack = rememberNavBackStack(NavSavedStateConfiguration, LoginRoute)
    val finish by rememberUpdatedState(onFinished)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<LoginRoute> {
                LoginRoot(
                    onOpenOtp = { phone ->
                        // A double tap on "continue" must not push two OTP screens with the same key.
                        val otp = OtpRoute(phone)
                        if (backStack.lastOrNull() != otp) backStack.add(otp)
                    },
                    onClose = { finish(AuthResult.Cancelled) },
                )
            }
            entry<OtpRoute> { route ->
                OtpRoot(
                    route = route,
                    onLoggedIn = { finish(AuthResult.LoggedIn) },
                    onBack = { backStack.removeLastOrNull() },
                )
            }
        },
    )
}
