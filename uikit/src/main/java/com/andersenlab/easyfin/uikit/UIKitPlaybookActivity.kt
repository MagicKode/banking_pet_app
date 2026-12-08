package com.andersenlab.easyfin.uikit

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemError
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemSuccess
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.playbook.DropdownMenus
import com.andersenlab.easyfin.uikit.playbook.OtherInputs
import com.andersenlab.easyfin.uikit.playbook.TextInputs
import com.andersenlab.easyfin.uikit.playbook.PlaybookPage

class UIKitPlaybookActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            Box(
                contentAlignment = Alignment.TopCenter,
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
                    .padding(16.dp)
            ) {
                var isError by rememberSaveable { mutableStateOf(false) }
                var modeState by rememberSaveable { mutableIntStateOf(0) }
                fun changeModeState(mode: Int) {
                    modeState = if (modeState == mode) 0 else mode
                }
                val onDateUpdated: (String) -> Unit = { date ->
                    Log.d("mytag", "Updated date: $date")
                }

                LazyColumn(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    item {
                        PlaybookPage(
                            modeState = modeState,
                            mode = 1,
                            text = "Dropdown menus",
                            onClick = ::changeModeState,
                            content = { DropdownMenus(isError) }
                        )
                    }

                    item {
                        PlaybookPage(
                            modeState = modeState,
                            mode = 2,
                            text = "Text inputs",
                            onClick = ::changeModeState,
                            content = { TextInputs(isError) }
                        )
                    }

                    item {
                        PlaybookPage(
                            modeState = modeState,
                            mode = 3,
                            text = "Other inputs (Data, OTP)",
                            onClick = ::changeModeState,
                            content = {
                                OtherInputs(
                                isError,
                                onDateUpdated = onDateUpdated
                            )
                            }
                        )
                    }
                }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .background(neutralWhite)
                        .padding(8.dp)
                ) {
                    Button(
                        colors = ButtonDefaults.buttonColors().copy(
                            containerColor = if (isError) systemError else systemSuccess
                        ),
                        onClick = { isError = !isError },
                    ) {
                        Text("Simulate Error")
                    }
                }
            }
        }
    }
}
