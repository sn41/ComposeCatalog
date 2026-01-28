package com.example.composecatalog

import android.content.Context
import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import java.util.Locale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

// --- ДЕМО МЕНЮ И ЛОКАЛИЗАЦИИ ---

@Composable
fun MenuAndLocalesDemos() = listOf(
    DemoItem("Dropdown Menu (Выпадающее)") {
        var expanded by remember { mutableStateOf(false) }
        var selectedOption by remember { mutableStateOf("Ничего не выбрано") }

        Box {
            OutlinedButton(onClick = { expanded = true }) {
                Text(selectedOption)
                Spacer(Modifier.width(8.dp))
                Icon(Icons.Default.ArrowForward, contentDescription = null, modifier = Modifier.rotate(90f))
            }

            // Само меню
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Настройки") },
                    onClick = {
                        selectedOption = "Настройки"
                        expanded = false
                    },
                    leadingIcon = { Icon(Icons.Default.Settings, null) }
                )
                DropdownMenuItem(
                    text = { Text("Поделиться") },
                    onClick = {
                        selectedOption = "Поделиться"
                        expanded = false
                    },
                    leadingIcon = { Icon(Icons.Default.Favorite, null) }
                )
                HorizontalDivider() // Разделитель
                DropdownMenuItem(
                    text = { Text("Выход", color = Color.Red) },
                    onClick = {
                        selectedOption = "Выход"
                        expanded = false
                    }
                )
            }
        }
    },

    DemoItem("Локализация (Живая смена)") {
        // Состояние для переключения языка внутри демо
        var isRussian by remember { mutableStateOf(false) }
        val targetLocale = if (isRussian) Locale("ru") else Locale("en")

        // ВАЖНЫЙ ТРЮК: Оборачиваем контент в локализованный контекст
        LocalizedContent(targetLocale) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Все строки внутри берутся через stringResource
                // И они будут меняться автоматически!
                Text(
                    text = stringResource(R.string.hello_world),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(Modifier.height(8.dp))

                Text(stringResource(R.string.current_language))

                Spacer(Modifier.height(16.dp))

                Button(onClick = { isRussian = !isRussian }) {
                    Text(stringResource(R.string.switch_lang))
                }
            }
        }
    }
)

// --- ВСПОМОГАТЕЛЬНАЯ ФУНКЦИЯ ДЛЯ ЛОКАЛИЗАЦИИ ---
// Она создает новый Context с принудительно установленной локалью

//Здесь мы используем CompositionLocalProvider. Это как "Dependency Injection" в Compose. Мы говорим: "Для всех элементов внутри этих скобок используй вот этот поддельный Контекст, в котором я принудительно выставил русский язык".
//
//Благодаря этому stringResource(R.string.xxx) смотрит в поддельный контекст и мгновенно выдает русскую строку, даже если телефон на английском.
@Composable
fun LocalizedContent(locale: Locale, content: @Composable () -> Unit) {
    val currentContext = LocalContext.current
    val localizedContext = remember(currentContext, locale) {
        currentContext.createLocalizedContext(locale)
    }

    // Подменяем LocalContext для всех вложенных элементов
    CompositionLocalProvider(LocalContext provides localizedContext) {
        content()
    }
}

// Extension-функция для создания контекста (обычный Android API)
fun Context.createLocalizedContext(locale: Locale): Context {
    val config = Configuration(resources.configuration)
    config.setLocale(locale)
    return createConfigurationContext(config)
}