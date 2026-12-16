package beka.codes.extra.feature.categories.di

import beka.codes.extra.feature.categories.presentation.CategoriesViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val categoriesModule = module {
    viewModelOf(::CategoriesViewModel)
}
