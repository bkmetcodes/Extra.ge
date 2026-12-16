package beka.codes.extra.feature.checkout.di

import beka.codes.extra.feature.checkout.presentation.CheckoutViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val checkoutModule = module {
    viewModelOf(::CheckoutViewModel)
}
