package co.uk.arties.presentation.customer.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.uk.arties.R
import co.uk.arties.presentation.customer.screens.profile.components.ProfileOption
import co.uk.arties.presentation.shared.components.SecondaryAppBar
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.background)
        ) {
            SecondaryAppBar(title = R.string.profile_screen_title) {
                //todo: onBackPressed()
            }
            Column(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .scrollable(
                        state = rememberScrollState(),
                        orientation = Orientation.Vertical
                    )
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(96.dp)
                        .background(
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            shape = MaterialTheme.shapes.small
                        )
                        .clip(MaterialTheme.shapes.small)
                        .clickable { }
                        .padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {  },
                        shape = RoundedCornerShape(50.dp),
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        ),
                        modifier = Modifier
                            .size(64.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_nav_profile),
                            contentDescription = "Notifications",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        modifier = Modifier.padding(horizontal = 8.dp),
                        text = "Jad Kuhail",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyLarge.copy(fontSize = 22.sp)
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Icon(
                        painter = painterResource(id = R.drawable.ic_arrow_next),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                ProfileOption(
                    topCornerRadius = 8.dp,
                    bottomCornerRadius = 8.dp,
                    icon = R.drawable.ic_profile_terms,
                    title = R.string.profile_screen_settings
                )

                Spacer(modifier = Modifier.height(8.dp))

                ProfileOption(
                    topCornerRadius = 8.dp,
                    bottomCornerRadius = 0.dp,
                    icon = R.drawable.ic_profile_password,
                    title = R.string.profile_screen_password
                )
                Spacer(modifier = Modifier.height(1.dp))
                ProfileOption(
                    topCornerRadius = 0.dp,
                    bottomCornerRadius = 0.dp,
                    icon = R.drawable.ic_profile_addresses,
                    title = R.string.profile_screen_addresses
                )
                Spacer(modifier = Modifier.height(1.dp))
                ProfileOption(
                    topCornerRadius = 0.dp,
                    bottomCornerRadius = 8.dp,
                    icon = R.drawable.ic_profile_orders,
                    title = R.string.profile_screen_orders
                )

                Spacer(modifier = Modifier.height(8.dp))

                ProfileOption(
                    topCornerRadius = 8.dp,
                    bottomCornerRadius = 0.dp,
                    icon = R.drawable.ic_profile_privacy,
                    title = R.string.profile_screen_privacy
                )
                Spacer(modifier = Modifier.height(1.dp))
                ProfileOption(
                    topCornerRadius = 0.dp,
                    bottomCornerRadius = 0.dp,
                    icon = R.drawable.ic_profile_terms,
                    title = R.string.profile_screen_terms
                )
                Spacer(modifier = Modifier.height(1.dp))
                ProfileOption(
                    topCornerRadius = 0.dp,
                    bottomCornerRadius = 8.dp,
                    icon = R.drawable.ic_profile_about,
                    title = R.string.profile_screen_about
                )

                Spacer(modifier = Modifier.height(8.dp))

                ProfileOption(
                    topCornerRadius = 8.dp,
                    bottomCornerRadius = 0.dp,
                    icon = R.drawable.ic_profile_delete,
                    tint = MaterialTheme.colorScheme.error,
                    title = R.string.profile_screen_delete
                )
                Spacer(modifier = Modifier.height(1.dp))
                ProfileOption(
                    topCornerRadius = 0.dp,
                    bottomCornerRadius = 8.dp,
                    icon = R.drawable.ic_profile_logout,
                    tint = MaterialTheme.colorScheme.error,
                    title = R.string.profile_screen_logout
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun ProfileScreenPreview() {
    ArtiesTheme {
        ProfileScreen()
    }
}