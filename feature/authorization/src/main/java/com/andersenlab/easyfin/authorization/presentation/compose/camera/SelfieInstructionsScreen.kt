package com.andersenlab.easyfin.authorization.presentation.compose.camera

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables.buttons.BackButton
import com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables.buttons.ContinueButton
import com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables.SelfieInstruction
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle

@Composable
fun SelfieInstructionsScreen(
    onClickBack: () -> Unit,
    onClickContinue: () -> Unit,
) {
    BackHandler { onClickBack() } // changing camera from Front to Back on systemBackPress

    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        BackButton(
            isWhite = false,
            onClick = onClickBack
        )

        Text(
            text = stringResource(R.string.camera_take_a_selfie),
            style = h3HeadlineMediumTextStyle,
            color = neutralBlack,
            modifier = Modifier
                .padding(vertical = 24.dp)
        )

        Text(
            text = stringResource(R.string.camera_the_bank_s_employees_need_this_information),
            style = body1TextStyle,
            color = neutralBlack,
            modifier = Modifier
                .padding(bottom = 16.dp)
        )

        SelfieInstruction(
            iconId = R.drawable.ar_on_you,
            textId = R.string.camera_instruction_1_hold_your_device
        )
        SelfieInstruction(
            iconId = R.drawable.visibility_small,
            textId = R.string.camera_instruction_2_make_sure_your_eyes
        )
        SelfieInstruction(
            iconId = R.drawable.eyeglasses,
            textId = R.string.camera_instruction_3_remove_anything
        )
        SelfieInstruction(
            iconId = R.drawable.wb_sunny,
            textId = R.string.camera_instruction_4_take_your_selfie
        )

        Spacer(
            modifier = Modifier.weight(1f)
        )

        ContinueButton(
            onClickContinue = onClickContinue
        )
    }
}
