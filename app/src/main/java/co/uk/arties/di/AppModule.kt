package co.uk.arties.di

import co.uk.arties.presentation.customer.screens.category.CategoryViewModel
import co.uk.arties.presentation.customer.screens.main.cart.CartViewModel
import co.uk.arties.presentation.customer.screens.main.feed.FeedViewModel
import co.uk.arties.presentation.customer.screens.main.home.HomeViewModel
import co.uk.arties.presentation.customer.screens.main.wishlist.WishlistViewModel
import co.uk.arties.presentation.customer.screens.product.ProductViewModel
import co.uk.arties.presentation.customer.screens.profile.ProfileViewModel
import co.uk.arties.presentation.customer.screens.search.SearchViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::WishlistViewModel)
    viewModelOf(::CartViewModel)
    viewModelOf(::FeedViewModel)
    viewModelOf(::ProductViewModel)
    viewModelOf(::ProfileViewModel)
    viewModelOf(::SearchViewModel)
    viewModelOf(::CategoryViewModel)
}