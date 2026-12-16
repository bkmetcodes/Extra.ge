package beka.codes.extra.feature.auth.di

import beka.codes.extra.feature.auth.presentation.login.LoginViewModel
import beka.codes.extra.feature.auth.presentation.otp.OtpViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val authModule = module {
    viewModelOf(::LoginViewModel)
    viewModelOf(::OtpViewModel)
}
