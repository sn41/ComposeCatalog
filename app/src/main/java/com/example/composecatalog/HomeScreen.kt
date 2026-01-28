package com.example.composecatalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Каталог Compose") }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.Companion.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val categories = listOf(
                "buttons" to "Кнопки (Buttons)",
                "text" to "Текст (Text)",
                "inputs" to "Поля ввода (Inputs)",
                "modifiers" to "Модификаторы (Modifiers)",
                "fabs" to "FAB (Плавающие кнопки)",
                "containers" to "Контейнеры (Row, Column, Box)",
                "animations" to "Анимации (Animations)",
                "menus" to "Меню и Локализация"
            )

            items(categories) { (route, title) ->
                CatalogCard(title = title, onClick = { navController.navigate(route) })
            }
        }
    }
}