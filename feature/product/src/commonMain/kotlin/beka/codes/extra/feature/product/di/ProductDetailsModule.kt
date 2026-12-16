package beka.codes.extra.feature.product.di

import beka.codes.extra.feature.product.presentation.ProductDetailsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val productModule = module {
    viewModelOf(::ProductDetailsViewModel)
}
