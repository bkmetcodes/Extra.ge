package beka.codes.extra.feature.auth.presentation.login

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import beka.codes.extra.core.designsystem.component.PlaceholderScreen
import beka.codes.extra.core.designsystem.resources.Res
import beka.codes.extra.core.designsystem.resources.continue_action
import beka.codes.extra.core.designsystem.resources.login
import beka.codes.extra.core.designsystem.resources.phone_number
import beka.codes.extra.core.mvi.CollectEffect
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
internal fun LoginRoot(
    onOpenOtp: (phone: String) -> Unit,
    onClose: () -> Unit,
    viewModel: LoginViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    CollectEffect(viewModel.effects) { effect ->
        when (effect) {
            is LoginEffect.OpenOtp -> onOpenOtp(effect.phone)
            LoginEffect.Close -> onClose()
        }
    }
    LoginScreen(state = state, onIntent = viewModel::onIntent)
}

@Composable
internal fun LoginScreen(state: LoginState, onIntent: (LoginIntent) -> Unit) {
    PlaceholderScreen(
        title = stringResource(Res.string.login),
        onBack = { onIntent(LoginIntent.CloseClicked) },
    ) {
        OutlinedTextField(
            value = state.phone,
            onValueChange = { onIntent(LoginIntent.PhoneChanged(it)) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(Res.string.phone_number)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
        )
        Button(
            onClick = { onIntent(LoginIntent.ContinueClicked) },
            enabled = state.canContinue,
            modifier = Modifier.fillMaxWidth(),
        ) { Text(stringResource(Res.string.continue_action)) }
    }
}
