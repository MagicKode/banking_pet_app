package com.andersenlab.easyfin.profile.impl.presentation.usermenu

import ObserveEffects
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.profile.impl.domain.model.MenuItem
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground

@Composable
internal fun UserMenuScreen(
    navigateBack: () -> Unit,
    navigateToMenuItem: (MenuItem) -> Unit,
    onSignOut: () -> Unit,
) {
    val viewModel: UserMenuViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ObserveEffects(viewModel.effectsFlow) { effect ->
        when (effect) {
            is UserMenuEffect.NavigateTo -> navigateToMenuItem(effect.menuItem)
            UserMenuEffect.NavigateBack -> navigateBack()
            UserMenuEffect.SignOut -> onSignOut()
        }
    }
    UserMenuContent(uiState = uiState, eventEmitter = viewModel::handleEvent)
}

@Composable
private fun UserMenuContent(
    uiState: UserMenuState,
    eventEmitter: (UserMenuEvent) -> Unit,
) {
    Scaffold(
        containerColor = mainPageBackground,
        topBar = {
            UserMenuTopAppBar(onBackClick = {
                eventEmitter(UserMenuEvent.BackClicked)
            })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            uiState.menuSections.forEach { section ->
                MenuCard(
                    titleRes = section.titleRes,
                    items = section.items,
                    onItemClick = { item ->
                        eventEmitter(UserMenuEvent.MenuItemClicked(item))
                    }
                )
            }
            SignOutCard(onClick = {
                eventEmitter(UserMenuEvent.SignOutClicked)
            })
        }
    }
}

@Preview
@Composable
private fun PreviewUserMenuScreen() {
    UserMenuScreen(
        navigateBack = {},
        navigateToMenuItem = {},
        onSignOut = {}
    )
}
