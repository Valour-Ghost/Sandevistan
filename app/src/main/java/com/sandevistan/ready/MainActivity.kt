package com.sandevistan.ready

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.sandevistan.ready.ui.navigation.SandevistanNavHost
import com.sandevistan.ready.ui.theme.SandevistanTerminalTheme
import com.sandevistan.ready.ui.theme.TerminalSurface

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SandevistanTerminalTheme {
                TerminalSurface(modifier = androidx.compose.ui.Modifier.fillMaxSize()) {
                    SandevistanNavHost()
                }
            }
        }
    }
}
