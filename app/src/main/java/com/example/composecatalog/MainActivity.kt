package com.example.composecatalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable

import androidx.compose.material3.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                CatalogApp()
            }
        }
    }
}

// --- НАВИГАЦИЯ И СТРУКТУРА ---

@Composable
fun CatalogApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("buttons") { DetailScreen("Кнопки", ButtonDemos(), navController) }
        composable("text") { DetailScreen("Текст и Шрифты", TextDemos(), navController) }
        composable("inputs") { DetailScreen("Поля ввода", InputDemos(), navController) }
        composable("modifiers") { DetailScreen("Модификаторы", ModifierDemos(), navController) }
        composable("fabs") { DetailScreen("FAB (Плавающие кнопки)", FabDemos(), navController) }
        composable("containers") { DetailScreen("Контейнеры (Layouts)", ContainerDemos(), navController) }
        composable("animations") { DetailScreen("Анимации", AnimationDemos(), navController) }
        composable("menus") { DetailScreen("Меню и Языки", MenuAndLocalesDemos(), navController) }
    }
}

// --- ГЛАВНЫЙ ЭКРАН (МЕНЮ) ---

// --- УНИВЕРСАЛЬНЫЙ ЭКРАН ДЕТАЛЕЙ ---

data class DemoItem(val title: String, val content: @Composable () -> Unit)

