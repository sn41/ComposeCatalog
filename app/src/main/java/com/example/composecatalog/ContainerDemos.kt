package com.example.composecatalog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalLayoutApi::class) // Для FlowRow
@Composable
fun ContainerDemos() = listOf(
    DemoItem("Row (В ряд)") {
        // Элементы идут слева направо
        Row(
            modifier = Modifier.Companion.fillMaxWidth().background(Color.Companion.LightGray),
            horizontalArrangement = Arrangement.SpaceEvenly // Распределить место
        ) {
            Box(Modifier.Companion.size(40.dp).background(Color.Companion.Red))
            Box(Modifier.Companion.size(40.dp).background(Color.Companion.Green))
            Box(Modifier.Companion.size(40.dp).background(Color.Companion.Blue))
        }
    },
    DemoItem("Column (В колонку)") {
        // Элементы идут сверху вниз
        Column(
            modifier = Modifier.Companion.fillMaxWidth().background(Color.Companion.LightGray)
                .padding(8.dp),
            horizontalAlignment = Alignment.Companion.CenterHorizontally // Выровнять по центру
        ) {
            Box(Modifier.Companion.size(60.dp, 20.dp).background(Color.Companion.Red))
            Spacer(Modifier.Companion.height(4.dp))
            Box(Modifier.Companion.size(60.dp, 20.dp).background(Color.Companion.Green))
            Spacer(Modifier.Companion.height(4.dp))
            Box(Modifier.Companion.size(60.dp, 20.dp).background(Color.Companion.Blue))
        }
    },
    DemoItem("Box (Наложение / Слои)") {
        // Элементы лежат друг на друге (как слои в фотошопе)
        Box(
            modifier = Modifier.Companion.size(100.dp).background(Color.Companion.Gray),
            contentAlignment = Alignment.Companion.Center // Центрируем контент
        ) {
            Box(Modifier.Companion.size(80.dp).background(Color.Companion.Red))
            Box(Modifier.Companion.size(50.dp).background(Color.Companion.Yellow))
            Text("Top", fontSize = 10.sp)
        }
    },
    DemoItem("FlowRow (Перенос строки)") {
        // Элементы переносятся на новую строку, если не влезают
        // (Аналог Flexbox wrap в CSS)
        FlowRow(
            modifier = Modifier.Companion.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            repeat(10) { index ->
                SuggestionChip(
                    onClick = {},
                    label = { Text("Тег #$index") }
                )
            }
        }
    }
)