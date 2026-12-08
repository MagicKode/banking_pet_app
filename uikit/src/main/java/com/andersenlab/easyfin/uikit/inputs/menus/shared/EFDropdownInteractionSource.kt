package com.andersenlab.easyfin.uikit.inputs.menus.shared

import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow

/**
 * This class allows to click on the whole dropdown composable area, not only on the button
 * (otherwise underlying BasicTextField composable intercepts clicks)
 */
internal class EFDropdownInteractionSource(
    val onClick: () -> Unit
) : MutableInteractionSource {
    override val interactions = MutableSharedFlow<Interaction>(
        extraBufferCapacity = 16,
        onBufferOverflow = BufferOverflow.DROP_OLDEST,
    )

    override suspend fun emit(interaction: Interaction) {
        if (interaction is PressInteraction.Release) {
            onClick()
        }
        interactions.emit(interaction)
    }

    override fun tryEmit(interaction: Interaction): Boolean {
        return interactions.tryEmit(interaction)
    }
}
