package com.example.composecatalog

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// 1. КНОПКИ
@Composable
fun ButtonDemos() = listOf(
    DemoItem("Обычная кнопка (Filled)") {
        Button(onClick = {}) { Text("Нажми меня") }
    },
    DemoItem("Контурная кнопка (Outlined)") {
        OutlinedButton(onClick = {}) { Text("Я в рамке") }
    },
    DemoItem("Текстовая кнопка (Text Button)") {
        TextButton(onClick = {}) { Text("Просто текст") }
    },
    DemoItem("Кнопка с иконкой") {
        Button(onClick = {}) {
            Icon(Icons.Default.Favorite, contentDescription = null)
            Spacer(Modifier.Companion.width(8.dp))
            Text("Лайк")
        }
    },
    DemoItem("Кнопка-иконка (IconButton)") {
        Row {
            IconButton(onClick = {}) { Icon(Icons.Default.Home, "Домой") }
            IconButton(onClick = {}) {
                Icon(
                    Icons.Default.Settings,
                    "Настройки",
                    tint = Color.Companion.Gray
                )
            }
        }
    },
    DemoItem("Кастомная форма (Shape)") {
        Button(
            onClick = {},
            shape = CutCornerShape(10.dp), // Срезанные углы
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF5722))
        ) {
            Text("Срезанные углы")
        }
    }
)