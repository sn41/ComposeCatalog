package com.example.composecatalog

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 4. МОДИФИКАТОРЫ (Самое интересное!)
@Composable
fun ModifierDemos() = listOf(
    DemoItem("Padding (Отступы)") {
        // Показываем вложенные боксы, чтобы было видно отступы
        Box(Modifier.Companion.background(Color.Companion.Yellow).padding(16.dp)) {
            Box(Modifier.Companion.background(Color.Companion.Red).padding(8.dp)) {
                Text("Текст внутри", color = Color.Companion.White)
            }
        }
    },
    DemoItem("Clip & Shape (Скругление)") {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            // Круг
            Box(
                Modifier.Companion.size(60.dp)
                    .clip(CircleShape)
                    .background(Color.Companion.Magenta),
                contentAlignment = Alignment.Companion.Center
            ) { Text("Круг", color = Color.Companion.White, fontSize = 10.sp) }

            // Скругленные углы
            Box(
                Modifier.Companion.size(60.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.Companion.Cyan),
                contentAlignment = Alignment.Companion.Center
            ) { Text("Round", fontSize = 10.sp) }
        }
    },
    DemoItem("Border (Граница)") {
        Box(
            Modifier.Companion
                .size(100.dp, 50.dp)
                .border(
                    width = 2.dp,
                    color = Color.Companion.Green,
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)
                )
                .background(Color.Companion.White), // Фон внутри границ
            contentAlignment = Alignment.Companion.Center
        ) {
            Text("Рамка")
        }
    },
    DemoItem("Shadow (Тень)") {
        Box(
            Modifier.Companion
                .shadow(
                    elevation = 10.dp,
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)
                )
                .background(Color.Companion.White)
                .padding(16.dp)
        ) {
            Text("Я летаю (Тень 10dp)")
        }
    },
    DemoItem("Gradient Background (Градиент)") {
        Box(
            Modifier.Companion
                .fillMaxWidth()
                .height(80.dp)
                .background(
                    brush = Brush.Companion.horizontalGradient(
                        colors = listOf(
                            Color.Companion.Blue,
                            Color.Companion.Magenta,
                            Color.Companion.Red
                        )
                    ),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
                ),
            contentAlignment = Alignment.Companion.Center
        ) {
            Text(
                "Градиентный фон",
                color = Color.Companion.White,
                fontWeight = FontWeight.Companion.Bold
            )
        }
    },
    DemoItem("Clickable (Нажми меня)") {
        var count by remember { mutableStateOf(0) }
        Box(
            Modifier.Companion
                .clip(androidx.compose.foundation.shape.RoundedCornerShape(8.dp))
                .background(Color.Companion.LightGray)
                .clickable { count++ } // <-- Делает элемент кликабельным
                .padding(20.dp)
        ) {
            Text("Нажатий: $count (Ripple эффект работает сам)")
        }
    }
)