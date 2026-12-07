package com.example.uikit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun UiKitTimer(
    modifier: Modifier = Modifier,
) {
    LoggerRender("UiKitTimer called")

    Column(
        modifier = modifier
            .size(296.dp, 100.dp)
            .background(UiKitColor.redGradientMain, shape = RoundedCornerShape(10.dp)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(7.dp))
        Text("Timer", fontSize = 12.sp, fontFamily = FontFamily(Font(R.font.poppins_reg)), color = Color.White)
        Spacer(Modifier.height(14.dp))
        Text("00:00", fontSize = 30.sp, fontFamily = FontFamily(Font(R.font.poppins_bold)), color = Color.White)
    }
}

@Preview
@Composable
private fun timerPr() {
    UiKitTimer()
}