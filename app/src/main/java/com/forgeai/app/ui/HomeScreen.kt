package com.forgeai.app.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.forgeai.app.R
import java.time.LocalDate

private val WeekdayShort = listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")
private val MonthNames = listOf(
    "Январь", "Февраль", "Март", "Апрель", "Май", "Июнь",
    "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"
)

@Composable
fun HomeScreen(
    onOpenChat: () -> Unit,
    onStartWorkout: () -> Unit,
    onOpenProfile: () -> Unit
) {
    Box(
        Modifier
            .fillMaxSize()
            .background(ForgeColors.LightBg)
    ) {
        HomeBackground()
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .padding(horizontal = 16.dp)
        ) {
            HomeHeader(onOpenProfile)
            Spacer(Modifier.height(16.dp))
            WeekCard()
            Spacer(Modifier.height(16.dp))
            WorkoutCard(onStartWorkout)
            Spacer(Modifier.height(24.dp))
            ProgressSection()
            Spacer(Modifier.height(110.dp))
        }
        AiInputBar(onClick = onOpenChat, modifier = Modifier.align(Alignment.BottomCenter))
    }
}

/** Красные фигуры фона (нарисованы кодом по макету 02). */
@Composable
private fun HomeBackground() {
    Canvas(Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        // верхний левый угол
        drawPath(
            Path().apply {
                moveTo(0f, 0f)
                lineTo(w * 0.46f, 0f)
                lineTo(w * 0.20f, h * 0.045f)
                lineTo(0f, h * 0.075f)
                close()
            },
            ForgeColors.Red
        )
        drawPath(
            Path().apply {
                moveTo(w * 0.30f, 0f)
                lineTo(w * 0.56f, 0f)
                lineTo(w * 0.38f, h * 0.022f)
                close()
            },
            ForgeColors.RedDark
        )
        // нижний правый угол
        drawPath(
            Path().apply {
                moveTo(w, h * 0.66f)
                lineTo(w, h)
                lineTo(w * 0.26f, h)
                lineTo(w * 0.52f, h * 0.90f)
                lineTo(w * 0.80f, h * 0.79f)
                close()
            },
            Brush.linearGradient(
                colors = listOf(ForgeColors.RedDark, ForgeColors.Red),
                start = Offset(w * 0.4f, h),
                end = Offset(w, h * 0.66f)
            )
        )
        drawPath(
            Path().apply {
                moveTo(w, h * 0.74f)
                lineTo(w, h * 0.765f)
                lineTo(w * 0.52f, h * 0.935f)
                lineTo(w * 0.47f, h * 0.935f)
                close()
            },
            Color.White.copy(alpha = 0.92f)
        )
    }
}

@Composable
private fun HomeHeader(onSettings: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(top = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("FORGE AI", style = headingStyle(30, ForgeColors.LightText))
        IconButton(onClick = onSettings) {
            Icon(
                imageVector = Icons.Filled.Settings,
                contentDescription = "Настройки",
                tint = ForgeColors.LightText,
                modifier = Modifier.size(34.dp)
            )
        }
    }
}

@Composable
private fun WeekCard() {
    val today = remember { LocalDate.now() }
    var selected by remember { mutableStateOf(today) }
    val monday = today.minusDays((today.dayOfWeek.value - 1).toLong())

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(horizontal = 14.dp, vertical = 14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Filled.CalendarMonth, null,
                    tint = ForgeColors.LightText,
                    modifier = Modifier.size(30.dp)
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    "${MonthNames[selected.monthValue - 1]} ${selected.year}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = ForgeColors.LightText
                )
                Spacer(Modifier.weight(1f))
                Icon(
                    Icons.Filled.KeyboardArrowRight, null,
                    tint = ForgeColors.LightText,
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(Modifier.height(10.dp))
            Row(Modifier.fillMaxWidth()) {
                for (i in 0..6) {
                    val date = monday.plusDays(i.toLong())
                    val isSelected = date == selected
                    val textColor = if (isSelected) Color.White else ForgeColors.LightText
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Column(
                            modifier = Modifier
                                .widthIn(min = 40.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (isSelected) ForgeColors.Red else Color.Transparent)
                                .clickable { selected = date }
                                .padding(horizontal = 6.dp, vertical = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                WeekdayShort[i],
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = textColor
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "${date.dayOfMonth}",
                                style = headingStyle(22, textColor)
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Box(
                            Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(if (isSelected) ForgeColors.Red else Color(0xFFC8C8CC))
                        )
                    }
                }
            }
        }
    }
}

/** Демо-данные карточки взяты из макета; позже будут заменены реальной программой. */
@Composable
private fun WorkoutCard(onStart: () -> Unit) {
    val dark = Color(0xFF121212)
    Box(
        Modifier
            .fillMaxWidth()
            .height(176.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(dark)
    ) {
        Image(
            painter = painterResource(R.drawable.home_dumbbell),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .width(190.dp)
        )
        Box(
            Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colorStops = arrayOf(
                            0f to dark,
                            0.42f to dark,
                            0.64f to Color.Transparent
                        )
                    )
                )
        )
        Canvas(Modifier.fillMaxSize()) {
            drawPath(
                Path().apply {
                    moveTo(0f, 0f)
                    lineTo(size.width * 0.34f, 0f)
                    lineTo(size.width * 0.10f, size.height * 0.20f)
                    lineTo(0f, size.height * 0.22f)
                    close()
                },
                ForgeColors.Red
            )
        }
        Column(
            Modifier
                .align(Alignment.CenterStart)
                .padding(start = 20.dp)
        ) {
            Text("Верх тела А", style = headingStyle(32, Color.White))
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Schedule, null, tint = Color.White, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("45–60 мин", color = Color.White, fontSize = 14.sp)
                Spacer(Modifier.width(10.dp))
                Box(
                    Modifier
                        .width(1.dp)
                        .height(16.dp)
                        .background(Color(0x66FFFFFF))
                )
                Spacer(Modifier.width(10.dp))
                Icon(Icons.Filled.FitnessCenter, null, tint = Color.White, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("5 упражнений", color = Color.White, fontSize = 14.sp)
            }
            Spacer(Modifier.height(14.dp))
            Button(
                onClick = onStart,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ForgeColors.Red,
                    contentColor = Color.White
                ),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(
                    horizontal = 18.dp,
                    vertical = 12.dp
                )
            ) {
                Text("Начать тренировку", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.width(10.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, null, modifier = Modifier.size(20.dp))
            }
        }
    }
}

/** Значения прогресса — демо из макета; реальной статистики пока нет. */
@Composable
private fun ProgressSection() {
    Row(
        Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            "Твой прогресс",
            style = headingStyle(22, ForgeColors.LightText),
            maxLines = 1
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                "За последние 7 дней",
                color = ForgeColors.Red,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1
            )
            Icon(
                Icons.Filled.KeyboardArrowDown, null,
                tint = ForgeColors.Red,
                modifier = Modifier.size(20.dp)
            )
        }
    }
    Spacer(Modifier.height(16.dp))
    Row(
        Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ProgressRing(percent = 71)
        Spacer(Modifier.width(14.dp))
        Box(
            Modifier
                .width(1.dp)
                .height(130.dp)
                .background(ForgeColors.Divider)
        )
        Spacer(Modifier.width(16.dp))
        Column(
            Modifier.height(130.dp),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            StatRow(Icons.Filled.FitnessCenter, "4 / 6", "Тренировок")
            StatRow(Icons.Filled.Timer, "3.5 ч", "Общее время")
            StatRow(Icons.Filled.Whatshot, "2 840", "Сожжено ккал")
        }
    }
}

@Composable
private fun ProgressRing(percent: Int) {
    Box(Modifier.size(150.dp), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val stroke = 15.dp.toPx()
            val inset = stroke / 2f
            val arcSize = Size(size.width - stroke, size.height - stroke)
            drawArc(
                color = Color(0xFFD9D9DC),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = stroke)
            )
            drawArc(
                color = ForgeColors.Red,
                startAngle = -90f,
                sweepAngle = 360f * percent / 100f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(verticalAlignment = Alignment.Bottom) {
                Text("$percent", style = headingStyle(40, ForgeColors.LightText))
                Text(
                    "%",
                    style = headingStyle(22, ForgeColors.LightText),
                    modifier = Modifier.padding(bottom = 6.dp)
                )
            }
            Text(
                "Посещаемость\nтренировок",
                fontSize = 12.sp,
                lineHeight = 14.sp,
                textAlign = TextAlign.Center,
                color = ForgeColors.LightText
            )
        }
    }
}

@Composable
private fun StatRow(icon: ImageVector, value: String, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = ForgeColors.Red, modifier = Modifier.size(30.dp))
        Spacer(Modifier.width(12.dp))
        Column {
            Text(value, style = headingStyle(20, ForgeColors.LightText))
            Text(label, fontSize = 13.sp, color = ForgeColors.LightMuted)
        }
    }
}

/** Строка ввода на месте «Быстрых действий». Нажатие открывает чат с клавиатурой. */
@Composable
private fun AiInputBar(onClick: () -> Unit, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(32.dp)
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        shape = shape,
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Row(
            Modifier
                .clip(shape)
                .clickable(onClick = onClick)
                .height(60.dp)
                .padding(start = 18.dp, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Outlined.ChatBubbleOutline, null,
                tint = ForgeColors.Red,
                modifier = Modifier.size(26.dp)
            )
            Spacer(Modifier.width(12.dp))
            Text(
                "Спроси ИИ-тренера…",
                color = ForgeColors.LightMuted,
                fontSize = 16.sp,
                modifier = Modifier.weight(1f)
            )
            Icon(
                Icons.Filled.Mic, null,
                tint = ForgeColors.LightMuted,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.width(10.dp))
            Box(
                Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(ForgeColors.Red),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.Send, null,
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}
