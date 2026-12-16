package beka.codes.extra.feature.auth.presentation.otp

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
import beka.codes.extra.core.designsystem.resources.error_generic
import beka.codes.extra.core.designsystem.resources.otp_sent_to
import beka.codes.extra.core.designsystem.resources.otp_title
import beka.codes.extra.core.designsystem.resources.verify
import beka.codes.extra.core.mvi.CollectEffect
import beka.codes.extra.core.navigation.OtpRoute
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
internal fun OtpRoot(
    route: OtpRoute,
    onLoggedIn: () -> Unit,
    onBack: () -> Unit,
    viewModel: OtpViewModel = koinViewModel { parametersOf(route) },
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    CollectEffect(viewModel.effects) { effect ->
        when (effect) {
            OtpEffect.LoggedIn -> onLoggedIn()
            OtpEffect.GoBack -> onBack()
        }
    }
    OtpScreen(state = state, onIntent = viewModel::onIntent)
}

@Composable
internal fun OtpScreen(state: OtpState, onIntent: (OtpIntent) -> Unit) {
    PlaceholderScreen(
        title = stringResource(Res.string.otp_title),
        subtitle = stringResource(Res.string.otp_sent_to, state.phone),
        onBack = { onIntent(OtpIntent.BackClicked) },
    ) {
        OutlinedTextField(
            value = state.code,
            onValueChange = { onIntent(OtpIntent.CodeChanged(it)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = state.hasError,
            supportingText = if (state.hasError) {
                { Text(stringResource(Res.string.error_generic)) }
            } else {
                null
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        )
        Button(
            onClick = { onIntent(OtpIntent.VerifyClicked) },
            enabled = state.canVerify,
            modifier = Modifier.fillMaxWidth(),
        ) { Text(stringResource(Res.string.verify)) }
    }
}
