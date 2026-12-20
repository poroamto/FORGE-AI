package com.forgeai.app

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.forgeai.app.ui.ChatScreen
import com.forgeai.app.ui.ChatState
import com.forgeai.app.ui.ComingSoonScreen
import com.forgeai.app.ui.ForgeColors
import com.forgeai.app.ui.ForgeNavBar
import com.forgeai.app.ui.ForgeTypography
import com.forgeai.app.ui.HomeScreen
import com.forgeai.app.ui.Tab

@Composable
fun ForgeApp() {
    var tab by remember { mutableStateOf(Tab.HOME) }
    var chatAutoFocus by remember { mutableStateOf(false) }
    val chatState = remember { ChatState() }

    // Тёмные экраны: Тренировки и Чат. Светлые: Главная и Профиль.
    val dark = tab == Tab.WORKOUTS || tab == Tab.CHAT

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !dark
            controller.isAppearanceLightNavigationBars = !dark
        }
    }

    MaterialTheme(
        colorScheme = lightColorScheme(primary = ForgeColors.Red),
        typography = ForgeTypography
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .background(if (dark) Color.Black else ForgeColors.LightBg)
        ) {
            Box(Modifier.weight(1f)) {
                when (tab) {
                    Tab.HOME -> HomeScreen(
                        onOpenChat = {
                            chatAutoFocus = true
                            tab = Tab.CHAT
                        },
                        onStartWorkout = { tab = Tab.WORKOUTS },
                        onOpenProfile = { tab = Tab.PROFILE }
                    )
                    Tab.WORKOUTS -> ComingSoonScreen("Тренировки", dark = true)
                    Tab.CHAT -> ChatScreen(
                        state = chatState,
                        autoFocus = chatAutoFocus,
                        onBack = {
                            chatAutoFocus = false
                            tab = Tab.HOME
                        }
                    )
                    Tab.PROFILE -> ComingSoonScreen("Профиль", dark = false)
                }
            }
            // На экране чата нижней навигации нет (как в макете 07)
            if (tab != Tab.CHAT) {
                ForgeNavBar(
                    selected = tab,
                    dark = dark,
                    onSelect = {
                        chatAutoFocus = false
                        tab = it
                    }
                )
            }
        }
    }
}
