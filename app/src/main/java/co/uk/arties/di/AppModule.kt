package co.uk.arties.di

import co.uk.arties.presentation.customer.screens.main.cart.CartViewModel
import co.uk.arties.presentation.customer.screens.main.feed.FeedViewModel
import co.uk.arties.presentation.customer.screens.main.home.HomeViewModel
import co.uk.arties.presentation.customer.screens.main.wishlist.WishlistViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::WishlistViewModel)
    viewModelOf(::CartViewModel)
    viewModelOf(::FeedViewModel)
}