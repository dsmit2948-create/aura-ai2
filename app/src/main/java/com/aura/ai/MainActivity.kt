package com.aura.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AuraApp() }
    }
}

private data class ChatMessage(val text: String, val fromUser: Boolean)

private val modes = listOf("Обычный чат", "Критик идей", "Генератор идей", "Аналитик")
private val models = listOf("Авто", "Claude Sonnet", "Claude Haiku")
private val themes = listOf("Тёмно-красная", "Кибер-синяя", "Светлая", "Фиолетовая")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuraApp() {
    var message by remember { mutableStateOf("") }
    var selectedModel by remember { mutableStateOf("Авто") }
    var selectedMode by remember { mutableStateOf(modes.first()) }
    var selectedTheme by remember { mutableStateOf(themes.first()) }
    var settingsOpen by remember { mutableStateOf(false) }
    var modelMenuOpen by remember { mutableStateOf(false) }
    var modeMenuOpen by remember { mutableStateOf(false) }
    val messages = remember {
        mutableStateListOf(
            ChatMessage("Товарищ, добро пожаловать в AURA 2576. 🐀\n\nЯ твой карманный ИИ: помогу разобраться с задачами, раскритиковать идеи или устроить мозговой штурм. Пролетарии всех вкладок, объединяйтесь!", false)
        )
    }

    val colors = when (selectedTheme) {
        "Кибер-синяя" -> darkColorScheme(primary = Color(0xFF55C8FF), secondary = Color(0xFF8A9CFF), background = Color(0xFF081522), surface = Color(0xFF102235))
        "Светлая" -> lightColorScheme(primary = Color(0xFF9E2635), secondary = Color(0xFF6D4C55), background = Color(0xFFF7F1F1), surface = Color.White)
        "Фиолетовая" -> darkColorScheme(primary = Color(0xFFC49AFF), secondary = Color(0xFF82D8D0), background = Color(0xFF171020), surface = Color(0xFF241A31))
        else -> darkColorScheme(primary = Color(0xFFE04B58), secondary = Color(0xFFFFB0B5), background = Color(0xFF160D10), surface = Color(0xFF261519))
    }

    MaterialTheme(colorScheme = colors) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("AURA 2576", fontWeight = FontWeight.Bold)
                            Text("🐀 ИИ на службе здравого смысла", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    },
                    actions = {
                        Box {
                            TextButton(onClick = { modelMenuOpen = true }) { Text(selectedModel) }
                            DropdownMenu(expanded = modelMenuOpen, onDismissRequest = { modelMenuOpen = false }) {
                                models.forEach { model -> DropdownMenuItem(text = { Text(model) }, onClick = { selectedModel = model; modelMenuOpen = false }) }
                            }
                        }
                        IconButton(onClick = { settingsOpen = true }) { Text("⚙", style = MaterialTheme.typography.titleLarge) }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
                )
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(padding)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.weight(1f)) {
                        OutlinedButton(onClick = { modeMenuOpen = true }, modifier = Modifier.fillMaxWidth()) {
                            Text("Режим: $selectedMode", maxLines = 1)
                        }
                        DropdownMenu(expanded = modeMenuOpen, onDismissRequest = { modeMenuOpen = false }) {
                            modes.forEach { mode -> DropdownMenuItem(text = { Text(mode) }, onClick = { selectedMode = mode; modeMenuOpen = false }) }
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(messages) { item ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = if (item.fromUser) Arrangement.End else Arrangement.Start) {
                            Surface(
                                color = if (item.fromUser) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(18.dp),
                                tonalElevation = 2.dp,
                                modifier = Modifier.widthIn(max = 320.dp)
                            ) {
                                Column(Modifier.padding(13.dp)) {
                                    Text(if (item.fromUser) "ТЫ" else "AURA 🐀", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                    Spacer(Modifier.height(4.dp))
                                    Text(item.text, style = MaterialTheme.typography.bodyLarge)
                                }
                            }
                        }
                    }
                }

                Surface(color = MaterialTheme.colorScheme.surface, shadowElevation = 8.dp) {
                    Row(
                        Modifier.fillMaxWidth().imePadding().padding(10.dp),
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = message,
                            onValueChange = { message = it },
                            modifier = Modifier.weight(1f),
                            placeholder = { Text("Прикажи, товарищ...") },
                            shape = RoundedCornerShape(22.dp),
                            maxLines = 5
                        )
                        Button(
                            onClick = {
                                val text = message.trim()
                                if (text.isNotEmpty()) {
                                    messages.add(ChatMessage(text, true))
                                    messages.add(ChatMessage(localReply(selectedMode), false))
                                    message = ""
                                }
                            },
                            modifier = Modifier.height(54.dp),
                            shape = CircleShape,
                            contentPadding = PaddingValues(horizontal = 16.dp)
                        ) { Text("➤") }
                    }
                }
            }
        }

        if (settingsOpen) {
            AlertDialog(
                onDismissRequest = { settingsOpen = false },
                title = { Text("Настройки AURA") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Оформление", fontWeight = FontWeight.Bold)
                        themes.forEach { theme ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(selected = selectedTheme == theme, onClick = { selectedTheme = theme })
                                Text(theme)
                            }
                        }
                        Divider()
                        Text("Персонаж: Крыса-товарищ 🐀", fontWeight = FontWeight.Bold)
                        Text("Юмор, лёгкий сарказм и коммунистические мемы — без потери полезности.", style = MaterialTheme.typography.bodySmall)
                    }
                },
                confirmButton = { TextButton(onClick = { settingsOpen = false }) { Text("Готово") } }
            )
        }
    }
}

private fun localReply(mode: String): String = when (mode) {
    "Критик идей" -> "Идея принята на предварительное заседание Политбюро. Пока это демонстрационный режим: подключим модель — и я разберу плюсы, минусы, риски и слабые места без поддакивания."
    "Генератор идей" -> "Мозговой штурм объявляется открытым! Пока я работаю в демонстрационном режиме. Следующим этапом подключим ИИ, чтобы генерировать полноценные варианты."
    "Аналитик" -> "Данные переданы в аналитический отдел. Сейчас это демонстрационный ответ; после подключения API смогу анализировать материалы и делать выводы."
    else -> "Сообщение принято, товарищ. Интерфейс AURA работает; настоящий ИИ подключим через защищённый сервер на следующем этапе."
}
