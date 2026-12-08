package com.andersenlab.easyfin.profile.impl.presentation.personaldata

import ObserveEffects
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.profile.impl.R
import com.andersenlab.easyfin.profile.impl.domain.model.PersonalDataSubgroup
import com.andersenlab.easyfin.uikit.other_elements.CircularLoader
import com.andersenlab.easyfin.uikit.other_elements.EmptyStateMessage
import com.andersenlab.easyfin.uikit.systemelements.NetworkErrorDialog
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground

@Composable
internal fun PersonalDataScreen(
    navigateBack: () -> Unit,
    navigateToSubgroup: (PersonalDataSubgroup) -> Unit
) {
    val viewModel: PersonalDataViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ObserveEffects(viewModel.effectsFlow) { effect ->
        when (effect) {
            PersonalDataEffect.NavigateBack -> navigateBack()
            is PersonalDataEffect.NavigateToSubgroup -> navigateToSubgroup(effect.subgroup)
        }
    }

    PersonalDataContent(uiState = uiState, eventEmitter = viewModel::handleEvent)
}

@Composable
private fun PersonalDataContent(
    uiState: PersonalDataState,
    eventEmitter: (PersonalDataEvent) -> Unit,
) {
    Scaffold(
        containerColor = mainPageBackground,
        topBar = {
            PersonalDataTopAppBar(onBackClick = {
                eventEmitter(PersonalDataEvent.BackClicked)
            })
        }
    ) { innerPadding ->
        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularLoader()
                }
            }

            uiState.error != null -> {
                NetworkErrorDialog(
                    onCloseDialog = {
                        eventEmitter.invoke(PersonalDataEvent.OnDismissErrorDialog)
                    }
                )
            }
            uiState.personalData != null -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(16.dp),
                    contentPadding = PaddingValues(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(uiState.sections) { section ->
                        SectionCard(section) {
                            eventEmitter(PersonalDataEvent.SubgroupClicked(section.personalDataSubgroup))
                        }
                    }
                }
            }
            else -> {
                EmptyStateMessage(messageResId = R.string.personal_data_empty_state_message)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPersonalDataScreen() {
    PersonalDataScreen(
        navigateBack = {},
        navigateToSubgroup = {}
    )
}
