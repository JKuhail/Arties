package co.uk.arties.presentation.customer.screens.profile.state

sealed class ProfileEffect {
    data object NavigateBack : ProfileEffect()
    data object NavigateToEditProfile : ProfileEffect()
    data object NavigateToSettings : ProfileEffect()
    data object NavigateToPassword : ProfileEffect()
    data object NavigateToAddresses : ProfileEffect()
    data object NavigateToOrders : ProfileEffect()
    data object NavigateToPrivacy : ProfileEffect()
    data object NavigateToTerms : ProfileEffect()
    data object NavigateToAbout : ProfileEffect()
    data object NavigateToDelete : ProfileEffect()
    data object NavigateToLogout : ProfileEffect()
}