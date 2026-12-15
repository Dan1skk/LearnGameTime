package com.example.uikit.bottombar

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R

@Preview(showBackground = true)
@Composable
private fun prBackrgrg() {
    UiKitBottomBar(
        statisticsClick = {},
        discoverClick = {},
        fabClick = {},
        chatClick = {},
        profileClick = {}
    )
}


@Composable
fun UiKitBottomBar(
    modifier: Modifier = Modifier,
    statisticsClick: () -> Unit,
    discoverClick: () -> Unit,
    fabClick: () -> Unit,
    chatClick: () -> Unit,
    profileClick: () -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .height(109.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.container__task_bar),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Top
        ) {
            UiKitFabItem(onClick = fabClick)
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(top = 45.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            UiKitBarItem(
                icon = R.drawable.statistics_icon,
                text = "Statistics",
                onClick = statisticsClick
            )
            UiKitBarItem(icon = R.drawable.location_pin, text = "Discover", onClick = discoverClick)
            Spacer(modifier = Modifier.width(64.dp))
            UiKitBarItem(icon = R.drawable.chat, "Chat", onClick = chatClick)
            UiKitBarItem(icon = R.drawable.profile, "Profile", onClick = profileClick)
        }

    }
}
