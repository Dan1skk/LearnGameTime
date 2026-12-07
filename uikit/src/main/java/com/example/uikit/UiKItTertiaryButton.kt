package com.example.uikit

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun UiKitTertiaryButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    img: Int,
    text: String
) {
    LoggerRender("UiKitTerriaryButton called")

    TextButton(onClick = onClick, modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(painter = painterResource(img), contentDescription = null)
            Spacer(Modifier.width(18.dp))
            Text(
                text = text,
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.poppins_reg)),
                color = Color.Black
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun buttonPr() {
    UiKitTertiaryButton(
        {},
        img = R.drawable.logout_icon,
        text = "Logout"
    )
}