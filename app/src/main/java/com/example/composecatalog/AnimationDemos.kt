package com.example.composecatalog

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


// В Compose анимации делаются очень просто через изменение состояния.
@Composable
fun AnimationDemos(): List<DemoItem> {
    // Состояния для анимаций (нужно помнить их)
    var isVisible by remember { mutableStateOf(false) }
    var isRound by remember { mutableStateOf(false) }
    var isBig by remember { mutableStateOf(false) }

    return listOf(
        DemoItem("AnimatedVisibility (Появление)") {
            Column {
                Button(onClick = { isVisible = !isVisible }) {
                    Text(if (isVisible) "Скрыть" else "Показать")
                }
                Spacer(Modifier.height(8.dp))

                // Магия Compose: контент плавно появляется и исчезает
                AnimatedVisibility(
                    visible = isVisible,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .background(Color.Magenta, RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Привет, я появился!", color = Color.White)
                    }
                }
            }
        },
        DemoItem("Animate*AsState (Свойства)") {
            // Анимируем цвет
            val animatedColor by animateColorAsState(
                targetValue = if (isBig) Color.Green else Color.Red,
                label = "color"
            )
            // Анимируем размер (float)
            val animatedSize by animateFloatAsState(
                targetValue = if (isBig) 150f else 60f,
                animationSpec = spring(dampingRatio = 0.4f), // Эффект пружины
                label = "size"
            )

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Button(onClick = { isBig = !isBig }) {
                    Text("Изменить размер и цвет")
                }
                Spacer(Modifier.height(16.dp))

                Box(
                    modifier = Modifier
                        .size(animatedSize.dp)
                        .background(animatedColor, CircleShape)
                )
            }
        }
    )
}