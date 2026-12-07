package com.example.uikit

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect

@Composable
fun LoggerRender(message: String) {
    SideEffect {
        Log.i("UiKit", message)
    }
}
