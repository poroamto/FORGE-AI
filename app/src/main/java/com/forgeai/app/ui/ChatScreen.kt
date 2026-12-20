package com.forgeai.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.delay

data class ChatMessage(val text: String, val fromUser: Boolean, val time: String)

private fun nowTime(): String =
    LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"))

/** Состояние чата живёт выше экрана, чтобы переписка не пропадала при переключении вкладок. */
class ChatState {
    val messages = mutableStateListOf(
        ChatMessage("Привет! Я твой ИИ-тренер. Чем могу помочь сегодня?", false, nowTime())
    )

    fun send(text: String) {
        val t = text.trim()
        if (t.isEmpty()) return
        messages.add(ChatMessage(t, true, nowTime()))
        // Заглушка: настоящий ИИ-сервер ещё не подключён.
        messages.add(ChatMessage("Подключение ИИ-сервера ещё не реализовано.", false, nowTime()))
    }
}

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun ChatScreen(state: ChatState, autoFocus: Boolean, onBack: () -> Unit) {
    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val focusRequester = remember { FocusRequester() }
    val keyboard = LocalSoftwareKeyboardController.current

    BackHandler(onBack = onBack)

    LaunchedEffect(Unit) {
        if (autoFocus) {
            delay(120)
            focusRequester.requestFocus()
            keyboard?.show()
        }
    }
    LaunchedEffect(state.messages.size) {
        if (state.messages.isNotEmpty()) {
            listState.animateScrollToItem(state.messages.lastIndex)
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        ChatHeader()
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(state.messages) { message -> MessageBubble(message) }
        }
        ChatInput(
            value = input,
            onChange = { input = it },
            focusRequester = focusRequester,
            onSend = {
                state.send(input)
                input = ""
            }
        )
    }
}

@Composable
private fun ChatHeader() {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(52.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(ForgeColors.DarkCard),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.Menu, "История чатов", tint = Color.White, modifier = Modifier.size(28.dp))
        }
        Spacer(Modifier.width(18.dp))
        Text("FORGE AI", style = headingStyle(24, Color.White))
        Spacer(Modifier.weight(1f))
        Icon(Icons.Filled.MoreVert, "Меню", tint = Color.White, modifier = Modifier.size(28.dp))
    }
    Box(
        Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(Color(0xFF2A2A2C))
    )
}

@Composable
private fun MessageBubble(message: ChatMessage) {
    Column(
        Modifier.fillMaxWidth(),
        horizontalAlignment = if (message.fromUser) Alignment.End else Alignment.Start
    ) {
        Box(
            Modifier
                .widthIn(max = 300.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(if (message.fromUser) ForgeColors.RedDark else ForgeColors.DarkCard)
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Text(message.text, color = Color.White, fontSize = 18.sp, lineHeight = 26.sp)
        }
        Spacer(Modifier.height(4.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(message.time, color = ForgeColors.DarkMuted, fontSize = 14.sp)
            if (message.fromUser) {
                Spacer(Modifier.width(8.dp))
                Text("✓", color = ForgeColors.DarkMuted, fontSize = 14.sp)
            }
        }
    }
}

/** Единая капсула: плюс, поле, микрофон и кнопка отправки внутри. */
@Composable
private fun ChatInput(
    value: String,
    onChange: (String) -> Unit,
    focusRequester: FocusRequester,
    onSend: () -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp)
            .clip(RoundedCornerShape(32.dp))
            .background(ForgeColors.DarkCard)
            .padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(44.dp)
                .clip(CircleShape)
                .clickable { /* меню «+» будет добавлено позже */ },
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.Add, "Добавить", tint = Color.White, modifier = Modifier.size(28.dp))
        }
        Spacer(Modifier.width(6.dp))
        BasicTextField(
            value = value,
            onValueChange = onChange,
            modifier = Modifier
                .weight(1f)
                .focusRequester(focusRequester),
            textStyle = TextStyle(color = Color.White, fontSize = 17.sp, fontFamily = BodyFont),
            cursorBrush = SolidColor(ForgeColors.Red),
            maxLines = 4,
            decorationBox = { inner ->
                Box(contentAlignment = Alignment.CenterStart) {
                    if (value.isEmpty()) {
                        Text("Написать сообщение…", color = ForgeColors.DarkMuted, fontSize = 17.sp)
                    }
                    inner()
                }
            }
        )
        if (value.isEmpty()) {
            Icon(Icons.Filled.Mic, "Голосовой ввод", tint = Color.White, modifier = Modifier.size(26.dp))
            Spacer(Modifier.width(10.dp))
        }
        Box(
            Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(ForgeColors.Red)
                .clickable(onClick = onSend),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.AutoMirrored.Filled.Send, "Отправить", tint = Color.White, modifier = Modifier.size(22.dp))
        }
    }
}
