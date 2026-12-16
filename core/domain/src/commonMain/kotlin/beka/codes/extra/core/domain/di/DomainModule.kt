package beka.codes.extra.core.domain.di

import beka.codes.extra.core.domain.session.LogoutUseCase
import beka.codes.extra.core.domain.session.ObserveIsLoggedInUseCase
import beka.codes.extra.core.domain.session.SaveSessionUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val domainModule = module {
    factoryOf(::ObserveIsLoggedInUseCase)
    factoryOf(::SaveSessionUseCase)
    factoryOf(::LogoutUseCase)
}
