package com.forgeai.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class Tab(val title: String, val icon: ImageVector) {
    HOME("Главная", Icons.Filled.Home),
    WORKOUTS("Тренировки", Icons.Filled.FitnessCenter),
    CHAT("ИИ-тренер", Icons.Outlined.ChatBubbleOutline),
    PROFILE("Профиль", Icons.Filled.Person)
}

@Composable
fun ForgeNavBar(selected: Tab, dark: Boolean, onSelect: (Tab) -> Unit) {
    val barColor = if (dark) Color(0xFF121214) else Color.White
    val idle = if (dark) ForgeColors.DarkMuted else Color(0xFF2B2B2E)
    val divider = if (dark) Color(0xFF2C2C2E) else ForgeColors.Divider

    Surface(
        color = barColor,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        shadowElevation = 16.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .height(78.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Tab.entries.forEachIndexed { index, tab ->
                if (index > 0) {
                    Box(
                        Modifier
                            .width(1.dp)
                            .height(38.dp)
                            .background(divider)
                    )
                }
                val active = tab == selected
                val tint = if (active) ForgeColors.Red else idle
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable { onSelect(tab) },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = tab.icon,
                        contentDescription = tab.title,
                        tint = tint,
                        modifier = Modifier.size(30.dp)
                    )
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = tab.title,
                        color = tint,
                        fontSize = 13.sp,
                        fontWeight = if (active) FontWeight.SemiBold else FontWeight.Medium,
                        maxLines = 1
                    )
                    Spacer(Modifier.height(3.dp))
                    Box(
                        Modifier
                            .width(40.dp)
                            .height(2.dp)
                            .background(if (active) ForgeColors.Red else Color.Transparent)
                    )
                }
            }
        }
    }
}
