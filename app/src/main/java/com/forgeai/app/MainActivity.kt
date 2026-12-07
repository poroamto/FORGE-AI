package com.forgeai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import java.time.YearMonth

private val Background = Color(0xFF101114)
private val SurfaceDark = Color(0xFF1C1E23)
private val Accent = Color(0xFFB8F36B)
private val MainText = Color(0xFFF4F4F4)
private val MutedText = Color(0xFF92959D)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ForgeApp()
        }
    }
}

private enum class Tab(val title: String, val symbol: String) {
    HOME("Главная", "⌂"),
    WORKOUTS("Тренировки", "▣"),
    STATS("Статистика", "▥"),
    AI("ИИ-тренер", "✦")
}

@Composable
fun ForgeApp() {
    var selectedTab by remember { mutableStateOf(Tab.HOME) }
    var workouts by remember { mutableStateOf(listOf<LocalDate>()) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Background,
            surface = SurfaceDark
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(containerColor = SurfaceDark) {
                    Tab.entries.forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = {
                                Text(tab.symbol, fontSize = 21.sp)
                            },
                            label = {
                                Text(tab.title, fontSize = 10.sp)
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Accent,
                                selectedTextColor = Accent,
                                indicatorColor = Color(0xFF303A27),
                                unselectedIconColor = MutedText,
                                unselectedTextColor = MutedText
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                when (selectedTab) {
                    Tab.HOME -> HomeScreen(
                        workouts.size,
                        onStart = { selectedTab = Tab.WORKOUTS }
                    )
                    Tab.WORKOUTS -> WorkoutScreen(
                        onComplete = {
                            workouts = workouts + LocalDate.now()
                        }
                    )
                    Tab.STATS -> StatsScreen(workouts)
                    Tab.AI -> AiScreen()
                }
            }
        }
    }
}

@Composable
private fun Page(
    title: String,
    subtitle: String,
    content: @Composable ColumnScope.() -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Background),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    "FORGE AI",
                    color = Accent,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    title,
                    color = MainText,
                    fontSize = 29.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(subtitle, color = MutedText, fontSize = 14.sp)
            }
        }
        item {
            Column(content = content)
        }
    }
}

@Composable
private fun Panel(content: @Composable ColumnScope.() -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content
        )
    }
}

@Composable
private fun ForgeButton(
    text: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(54.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Accent,
            contentColor = Color(0xFF151710)
        )
    ) {
        Text(text, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun HomeScreen(count: Int, onStart: () -> Unit) {
    Page(
        "Твой прогресс",
        "Становись сильнее шаг за шагом"
    ) {
        Panel {
            Text("Добро пожаловать!", color = MainText, fontSize = 20.sp,
                fontWeight = FontWeight.Bold)
            Text(
                "Твоя цель — регулярность, правильная техника и постепенный прогресс.",
                color = MutedText
            )
            ForgeButton("Начать тренировку", onStart)
        }

        Panel {
            Text("Твоя активность", color = MainText,
                fontWeight = FontWeight.Bold)
            Text("$count", color = Accent, fontSize = 36.sp,
                fontWeight = FontWeight.Bold)
            Text("Отмеченных тренировок", color = MutedText)
        }

        Panel {
            Text("Совет дня", color = Accent, fontWeight = FontWeight.Bold)
            Text(
                "Не торопись увеличивать нагрузку. Сначала освой правильную технику.",
                color = MainText
            )
        }
    }
}

@Composable
private fun WorkoutScreen(onComplete: () -> Unit) {
    var completed by remember { mutableStateOf(false) }

    Page("Тренировки", "Выбирай занятие в удобном темпе") {
        Panel {
            Text("Тренировка A", color = MainText,
                fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("Базовая тренировка всего тела", color = MutedText)
            Text("• Приседания без веса", color = MainText)
            Text("• Отжимания от удобной опоры", color = MainText)
            Text("• Ягодичный мостик", color = MainText)
            Text("• Упражнение «птица-собака»", color = MainText)
            Text("• Спокойная растяжка", color = MainText)

            ForgeButton(
                if (completed) "Занятие отмечено" else "Отметить тренировку"
            ) {
                if (!completed) {
                    onComplete()
                    completed = true
                }
            }
        }

        Panel {
            Text("Важно", color = Accent, fontWeight = FontWeight.Bold)
            Text(
                "Начинай с комфортного уровня. Не тренируйся через боль. "
                    + "Оставляй время на восстановление.",
                color = MainText
            )
        }
    }
}

@Composable
private fun StatsScreen(workouts: List<LocalDate>) {
    val today = LocalDate.now()
    val month = YearMonth.now()
    val monthCount = workouts.count {
        YearMonth.from(it) == month
    }

    Page("Статистика", "Следи за регулярностью занятий") {
        Panel {
            Text("Всего тренировок", color = MutedText)
            Text(
                "${workouts.size}",
                color = Accent,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold
            )
            Text("За этот месяц: $monthCount", color = MainText)
        }

        Panel {
            Text(
                "Календарь активности",
                color = MainText,
                fontWeight = FontWeight.Bold
            )
            val firstDay = month.atDay(1).dayOfWeek.value - 1
            val days = month.lengthOfMonth()

            for (week in 0..5) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    for (day in 0..6) {
                        val number = week * 7 + day - firstDay + 1
                        if (number in 1..days) {
                            val date = month.atDay(number)
                            val active = workouts.contains(date)
                            Box(
                                modifier = Modifier
                                    .size(35.dp)
                                    .background(
                                        if (active) Accent else Color(0xFF303238),
                                        RoundedCornerShape(9.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    "$number",
                                    color = if (active) Color.Black else MainText,
                                    fontSize = 12.sp
                                )
                            }
                        } else {
                            Spacer(Modifier.size(35.dp))
                        }
                    }
                }
            }
            Text(
                "Сегодня: ${today.dayOfMonth}.${today.monthValue}",
                color = MutedText
            )
        }

        Panel {
            Text("История занятий", color = MainText,
                fontWeight = FontWeight.Bold)
            if (workouts.isEmpty()) {
                Text("Пока нет отмеченных тренировок", color = MutedText)
            } else {
                workouts.asReversed().forEach {
                    Text("✓  $it", color = Accent)
                }
            }
        }
    }
}

@Composable
private fun AiScreen() {
    var message by remember { mutableStateOf("") }

    Page("ИИ-тренер", "Твой будущий интеллектуальный помощник") {
        Panel {
            Text("FORGE AI", color = Accent, fontSize = 22.sp,
                fontWeight = FontWeight.Bold)
            Text(
                "Здесь будет полноценный облачный ИИ-чат с контекстом, "
                    + "помощью в тренировках и персональными рекомендациями.",
                color = MainText
            )
            Text(
                "Подключение ИИ-сервера ещё не реализовано.",
                color = MutedText
            )
        }

        Panel {
            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Напиши сообщение...") },
                enabled = false
            )
            Text("Чат станет доступен после подключения ИИ.", color = MutedText)
        }
    }
}
