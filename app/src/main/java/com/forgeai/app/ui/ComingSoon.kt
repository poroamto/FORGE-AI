package com.forgeai.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/** Временная заглушка для экранов, которые ещё не сделаны по дизайну. */
@Composable
fun ComingSoonScreen(title: String, dark: Boolean) {
    val bg = if (dark) Color.Black else ForgeColors.LightBg
    val fg = if (dark) ForgeColors.DarkText else ForgeColors.LightText
    val muted = if (dark) ForgeColors.DarkMuted else ForgeColors.LightMuted
    Box(
        Modifier
            .fillMaxSize()
            .background(bg)
            .statusBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(title, style = headingStyle(28, fg))
            Spacer(Modifier.height(8.dp))
            Text("Экран в разработке", color = muted)
        }
    }
}
