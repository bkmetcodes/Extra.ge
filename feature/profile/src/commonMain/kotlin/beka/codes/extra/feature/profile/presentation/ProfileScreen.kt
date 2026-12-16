package beka.codes.extra.feature.profile.presentation

import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import beka.codes.extra.core.designsystem.component.DemoAction
import beka.codes.extra.core.designsystem.component.PlaceholderScreen
import beka.codes.extra.core.designsystem.resources.Res
import beka.codes.extra.core.designsystem.resources.demo_logged_in
import beka.codes.extra.core.designsystem.resources.error_generic
import beka.codes.extra.core.designsystem.resources.login
import beka.codes.extra.core.designsystem.resources.logout
import beka.codes.extra.core.designsystem.resources.tab_profile
import beka.codes.extra.core.mvi.CollectEffect
import beka.codes.extra.core.navigation.Navigator
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProfileRoot(
    navigator: Navigator,
    viewModel: ProfileViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    CollectEffect(viewModel.effects) { effect ->
        when (effect) {
            is ProfileEffect.Navigate -> navigator.navigate(effect.route)
        }
    }
    ProfileScreen(state = state, onIntent = viewModel::onIntent)
}

/** Open to guests; the profile sub-screens will be gated individually. */
@Composable
fun ProfileScreen(state: ProfileState, onIntent: (ProfileIntent) -> Unit) {
    PlaceholderScreen(title = stringResource(Res.string.tab_profile)) {
        when (state.isLoggedIn) {
            null -> CircularProgressIndicator()
            true -> {
                Text(stringResource(Res.string.demo_logged_in))
                if (state.isLoggingOut) {
                    CircularProgressIndicator()
                } else {
                    DemoAction(stringResource(Res.string.logout)) { onIntent(ProfileIntent.LogoutClicked) }
                }
                if (state.hasError) {
                    Text(stringResource(Res.string.error_generic), color = MaterialTheme.colorScheme.error)
                }
            }
            false -> Button(onClick = { onIntent(ProfileIntent.LoginClicked) }) { Text(stringResource(Res.string.login)) }
        }
    }
}
