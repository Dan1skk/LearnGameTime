package com.example.uikit

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Composable
fun UiKitInputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    trailIco: Boolean = false
) {
    LoggerRender("UiKitInputField called")
    var textVisible by remember { mutableStateOf(true) }

    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = {
            Text(
                placeholder,
                fontSize = 12.sp,
                fontFamily = FontFamily(Font(R.font.sans_regular))
            )
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = UiKitColor.redMain,
            unfocusedIndicatorColor = UiKitColor.redMain
        ),
        trailingIcon = {
            if (trailIco) {
                Icon(
                    painter = painterResource(R.drawable.visible),
                    contentDescription = null,
                    modifier = Modifier.clickable(onClick = { textVisible = !textVisible })
                )
            }
        },
        visualTransformation =
            if (textVisible) {
                VisualTransformation.None
            } else PasswordVisualTransformation(),
        keyboardOptions = if (trailIco) {
            KeyboardOptions(keyboardType = KeyboardType.Password)
        } else KeyboardOptions.Default
    )
}
