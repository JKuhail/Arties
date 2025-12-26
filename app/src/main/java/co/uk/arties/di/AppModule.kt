package co.uk.arties.di

import co.uk.arties.presentation.customer.screens.main.home.HomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::HomeViewModel)
}