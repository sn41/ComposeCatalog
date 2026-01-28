package com.example.composecatalog

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp

// 2. ТЕКСТ
@Composable
fun TextDemos() = listOf(
    DemoItem("Размеры шрифтов (Typography)") {
        Column {
            Text(
                "Display Large",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 24.sp
            ) // Уменьшил для примера
            Text("Headline Medium", style = MaterialTheme.typography.headlineMedium)
            Text("Body Large (обычный)", style = MaterialTheme.typography.bodyLarge)
            Text("Label Small", style = MaterialTheme.typography.labelSmall)
        }
    },
    DemoItem("Стилизация (Жирный, Курсив, Цвет)") {
        Column {
            Text("Жирный текст", fontWeight = FontWeight.Companion.Bold)
            Text("Курсивный текст", fontStyle = FontStyle.Companion.Italic)
            Text("Цветной текст", color = Color.Companion.Blue)
            Text("Зачеркнутый текст", textDecoration = TextDecoration.Companion.LineThrough)
        }
    },
    DemoItem("AnnotatedString (Разные стили в одной строке)") {
        Text(
            buildAnnotatedString {
                append("Это ")
                withStyle(
                    style = SpanStyle(
                        color = Color.Companion.Red,
                        fontWeight = FontWeight.Companion.Bold
                    )
                ) {
                    append("важное")
                }
                append(" слово.")
            }
        )
    }
)