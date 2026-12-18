package com.example.uikit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun UiKitButton(
    onClick: () -> Unit,
    name: String,
    modifier: Modifier = Modifier,
    enabledState: Boolean = true
) {
    LoggerRender("UiKitButton called")

    TextButton(
        onClick = onClick,
        modifier = modifier
            .size(width = 224.dp, height = 58.dp)
            .background(
                UiKitColor.redGradientMain,
                RoundedCornerShape(100),
                alpha = if (!enabledState) 0.5f else 1f
            ),
        shape = RoundedCornerShape(100),
        enabled = enabledState,
        colors = ButtonDefaults.textButtonColors(
            containerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            contentColor = Color.White,
            disabledContentColor = Color.White.copy(alpha = 0.7f)
        )
        ) {
        Text(
            name,
            fontFamily = FontFamily(Font(R.font.poppins_semibold)),
            fontSize = 14.sp,
        )
    }
}
