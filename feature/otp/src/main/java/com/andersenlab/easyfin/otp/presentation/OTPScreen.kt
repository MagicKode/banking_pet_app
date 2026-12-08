package com.andersenlab.easyfin.otp.presentation

import android.annotation.SuppressLint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.core.domain.model.FeatureType
import com.andersenlab.easyfin.core.domain.model.OtpPayload
import com.andersenlab.easyfin.otp.R
import com.andersenlab.easyfin.otp.presentation.viewmodel.OTPViewModel
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.inputs.otp.EF_OTP_Group
import com.andersenlab.easyfin.uikit.systemelements.EFNotificationDialog
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemError
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemLink
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle
import com.andersenlab.easyfin.uikit.theme.h4HeadlineMediumTextStyle
import com.andersenlab.easyfin.uikit.theme.s1SubtitleTextStyle
import kotlinx.coroutines.delay

private const val COUNTDOWN = 3 * 60

@SuppressLint("DefaultLocale")
@Composable
fun OTPScreen(
    pesel: String = "",
    feature: FeatureType,
    onClickBack: () -> Unit,
    onFillOTP: (otp: OtpPayload) -> Unit,
) {
    val viewModel: OTPViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onUpdateState(feature, pesel)
    }

    OTPScreenContent(
        state = state,
        onClickBack = onClickBack,
        onFillOTP = onFillOTP,
        onClickResendOTP = { viewModel.onRequestOtp() },
        onUpdateOtpState = { otp -> viewModel.onUpdateOtp(otp) },
        onValidateOtp = { viewModel.onValidateOtp() },
        onUpdateIsOtpUpdated = { value -> viewModel.onUpdateIsOtpUpdated(value) },
        onUpdateIsOtpValidated = { value -> viewModel.onUpdateIsOtpValidated(value) },
    )
}

@Composable
fun OTPScreenContent(
    state: OtpState,
    onClickBack: () -> Unit,
    onFillOTP: (otp: OtpPayload) -> Unit,
    onClickResendOTP: () -> Unit,
    onUpdateOtpState: (String) -> Unit,
    onValidateOtp: () -> Unit,
    onUpdateIsOtpUpdated: (Boolean) -> Unit,
    onUpdateIsOtpValidated: (Boolean) -> Unit
) {
    var isLoaderShown by remember { mutableStateOf(false) }
    var isShowInvalidOtpNotification by remember { mutableStateOf(false) }
    var timer by remember { mutableIntStateOf(COUNTDOWN) }
    val formattedSeconds = String.format("%02d", timer % 60)
    val focusManager = LocalFocusManager.current
    var otpResetKey by remember { mutableIntStateOf(0) }

    LaunchedEffect(timer) {
        while (timer > 0) {
            delay(1000)
            if (!isLoaderShown) timer--
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(bottom = 16.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { focusManager.clearFocus() }
    ) {
        EFBackButton(
            onClick = onClickBack,
            modifier = Modifier.offset(x = (-16).dp)
        )

        Text(
            text = stringResource(R.string.signup_enter_otp),
            style = h3HeadlineMediumTextStyle,
            color = neutralBlack,
            modifier = Modifier
                .padding(top = 24.dp)
        )

        Text(
            text = stringResource(R.string.signup_please_enter_the_6_digit_code),
            style = body1TextStyle,
            color = neutralBlack,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 32.dp)
        )

        key(otpResetKey) {
            EF_OTP_Group(
                size = 6,
                getOTPText = { otp ->
                    onUpdateOtpState(otp)
                },
                isError = timer <= 0,
                supportingText = stringResource(R.string.otp_expired),
                modifier = Modifier.fillMaxWidth()
            )
        }

        if (state.isOtpUpdated) {
            if (timer > 0) {
                onUpdateIsOtpUpdated(false)
                isLoaderShown = true
                onValidateOtp()
            }
        }

        LaunchedEffect(state.isOtpValidated) {
            if (state.isOtpValidated) {
                onUpdateIsOtpValidated(false)
                isLoaderShown = false
                when (state.isOtpValid) {
                    true -> {
                        onFillOTP(state.otpPayload)
                    }

                    false -> {
                        isShowInvalidOtpNotification = true
                    }
                }
            }
        }

        LaunchedEffect(state.isServerError) {
            if (state.isServerError) {
                onClickBack()
            }
        }

        Spacer(
            modifier = Modifier.weight(1f)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (timer <= 0) {
                    stringResource(
                        R.string.signup_otp_expired
                    )
                } else {
                    "${timer / 60}:$formattedSeconds"
                },
                style = h4HeadlineMediumTextStyle,
                color = if (timer <= 0) systemError else neutralBlack,
                modifier = Modifier
            )

            TextButton(
                onClick = {
                    timer = COUNTDOWN
                    otpResetKey++
                    onClickResendOTP()
                }
            ) {
                Text(
                    text = stringResource(R.string.signup_resend_otp),
                    style = s1SubtitleTextStyle,
                    color = systemLink,
                )
            }
        }

        Spacer(
            modifier = Modifier.weight(2f)
        )
    }

    if (isLoaderShown) {
        Dialog(
            onDismissRequest = { }
        ) {
            CircularProgressIndicator(
                color = accentYellowPrimary,
                trackColor = accentGrayTetriary,
            )
        }
    }

    if (isShowInvalidOtpNotification) {
        EFNotificationDialog(
            titleText = stringResource(R.string.invalid_otp),
            bodyText = stringResource(R.string.notification_text),
            buttonText = stringResource(R.string.ok)
        ) {
            isShowInvalidOtpNotification = false
        }
    }
}

@Preview
@Composable
fun PreviewOTPScreen() {
    OTPScreenContent(
        state = OtpState(),
        onClickBack = { },
        onFillOTP = { },
        onClickResendOTP = { },
        onUpdateOtpState = { },
        onValidateOtp = { },
        onUpdateIsOtpUpdated = { },
        onUpdateIsOtpValidated = { }
    )
}
