package beka.codes.extra.feature.merchant.di

import beka.codes.extra.feature.merchant.presentation.MerchantViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val merchantModule = module {
    viewModelOf(::MerchantViewModel)
}
