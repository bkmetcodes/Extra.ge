package beka.codes.extra.feature.basket.di

import beka.codes.extra.feature.basket.presentation.BasketViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val basketModule = module {
    viewModelOf(::BasketViewModel)
}
