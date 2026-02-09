package co.uk.arties.presentation.customer.screens.profile.state

sealed class ProfileEvent {
    data object OnBackClicked : ProfileEvent()
    data object OnEditProfileClicked : ProfileEvent()
    data object OnSettingsClicked : ProfileEvent()
    data object OnPasswordClicked : ProfileEvent()
    data object OnAddressesClicked : ProfileEvent()
    data object OnOrdersClicked : ProfileEvent()
    data object OnPrivacyClicked : ProfileEvent()
    data object OnTermsClicked : ProfileEvent()
    data object OnAboutClicked : ProfileEvent()
    data object OnDeleteClicked : ProfileEvent()
    data object OnLogoutClicked : ProfileEvent()
}