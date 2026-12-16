package beka.codes.extra.feature.wishlist.di

import beka.codes.extra.feature.wishlist.presentation.WishlistViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val wishlistModule = module {
    viewModelOf(::WishlistViewModel)
}
