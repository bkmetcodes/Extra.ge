package beka.codes.extra.feature.result.di

import beka.codes.extra.feature.result.presentation.ResultViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val resultModule = module {
    viewModelOf(::ResultViewModel)
}
