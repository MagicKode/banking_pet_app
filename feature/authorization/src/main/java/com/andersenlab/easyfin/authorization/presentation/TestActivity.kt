package com.andersenlab.easyfin.authorization.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.other_elements.EFSegmentToggle
import com.andersenlab.easyfin.uikit.other_elements.EFTopAppBar

class TestActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
            ) {
                EFTopAppBar(
                    title = "Title",
                    onClickBack = { },
                    onClickAttach = {},
                    onClickCalendar = {},
                    onClickMenu = {}
                )

                val list = listOf("First", "Second", "Third")

                Box(
                    modifier = Modifier.padding(16.dp)
                ) {
                    EFSegmentToggle(
                        segments = list,
                        onSelect = {}
                    )
                }
            }
        }
    }
}
