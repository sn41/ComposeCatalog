package com.example.composecatalog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment

// 3. ПОЛЯ ВВОДА
@Composable
fun InputDemos(): List<DemoItem> {
    // Внимание: для полей ввода нужно состояние
    var text1 by remember { mutableStateOf("") }
    var text2 by remember { mutableStateOf("") }
    var text3 by remember { mutableStateOf("Пароль") }

    return listOf(
        DemoItem("Outlined TextField (Стандарт)") {
            OutlinedTextField(
                value = text1,
                onValueChange = { text1 = it },
                label = { Text("Имя") },
                placeholder = { Text("Введите имя") }
            )
        },
        DemoItem("Filled TextField (С заливкой)") {
            TextField(
                value = text2,
                onValueChange = { text2 = it },
                label = { Text("Комментарий") }
            )
        },
        DemoItem("С иконкой и ошибкой") {
            OutlinedTextField(
                value = text3,
                onValueChange = { text3 = it },
                label = { Text("Email") },
                leadingIcon = { Icon(Icons.Outlined.Email, null) },
                isError = text3.length < 5, // Пример валидации
                supportingText = { if (text3.length < 5) Text("Минимум 5 символов") }
            )
        },
        DemoItem("Switch & Checkbox") {
            var checked by remember { mutableStateOf(true) }
            var switched by remember { mutableStateOf(true) }
            Column {
                Row(verticalAlignment = Alignment.Companion.CenterVertically) {
                    Checkbox(checked = checked, onCheckedChange = { checked = it })
                    Text("Чекбокс")
                }
                Row(verticalAlignment = Alignment.Companion.CenterVertically) {
                    Switch(checked = switched, onCheckedChange = { switched = it })
                    Text("Переключатель")
                }
            }
        }
    )
}