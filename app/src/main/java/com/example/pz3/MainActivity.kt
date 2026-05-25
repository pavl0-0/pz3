package com.example.pz3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.ButtonDefaults

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TasksScreen()
                }
            }
        }
    }
}

@Composable
fun TasksScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { Level1MonthTask() }
        item { Level2NotesTask() }
        item { Level3JournalTask() }
        item { Level4KnapsackTask() }
    }
}

@Composable
fun Level1MonthTask() {
    var monthNumber by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Рівень 1: Назва місяця", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = monthNumber,
                onValueChange = { monthNumber = it },
                label = { Text("Номер місяця (1-12)") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    val num = monthNumber.toIntOrNull()
                    result = when (num) {
                        1 -> "Січень"; 2 -> "Лютий"; 3 -> "Березень"; 4 -> "Квітень"
                        5 -> "Травень"; 6 -> "Червень"; 7 -> "Липень"; 8 -> "Серпень"
                        9 -> "Вересень"; 10 -> "Жовтень"; 11 -> "Листопад"; 12 -> "Грудень"
                        else -> "Невірний номер"
                    }
                },
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text("Дізнатися")
            }
            if (result.isNotEmpty()) {
                Text("Результат: $result", modifier = Modifier.padding(top = 8.dp), color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
fun Level2NotesTask() {
    var noteText by remember { mutableStateOf("") }
    val notes = remember { mutableStateListOf<String>() }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Рівень 2: Нотатки", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = noteText,
                    onValueChange = { noteText = it },
                    label = { Text("Текст нотатки") },
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = {
                    if (noteText.isNotBlank()) {
                        notes.add(noteText)
                        noteText = ""
                    }
                }) {
                    Text("Додати")
                }
            }
            Column(modifier = Modifier.padding(top = 8.dp)) {
                notes.forEach { note ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Text(note, modifier = Modifier.weight(1f))
                        TextButton(onClick = { notes.remove(note) }) {
                            Text("Видалити", color = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }
    }
}

data class Student(val id: Int, val name: String)

@Composable
fun Level3JournalTask() {
    val students = remember {
        listOf(
            Student(1, "Андрій"),
            Student(2, "Владислав"),
            Student(3, "Павло"),
            Student(4, "Володимир"),
            Student(5, "Іван")
        )
    }

    val lessons = remember { listOf("Лекція 1", "Практика 1", "Практика 2", "Семінар") }
    var selectedLesson by remember { mutableStateOf(lessons.first()) }

    val attendance = remember { mutableStateMapOf<Pair<Int, String>, Boolean>() }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Рівень 3: Журнал відвідувань", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("Мобільна розробка - Практика №3", style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                lessons.forEach { lesson ->
                    val isSelected = selectedLesson == lesson
                    Button(
                        onClick = { selectedLesson = lesson },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    ) {
                        Text(lesson)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text("Відмітьте присутніх на: $selectedLesson", fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(vertical = 4.dp))

            students.forEach { student ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val key = Pair(student.id, selectedLesson)
                    Checkbox(
                        checked = attendance[key] ?: false,
                        onCheckedChange = { isChecked -> attendance[key] = isChecked }
                    )
                    Text(student.name)
                }
            }
        }
    }
}

data class Item(val name: String, val weight: Double, val value: Double)

@Composable
fun Level4KnapsackTask() {
    var capacityStr by remember { mutableStateOf("5") }
    var result by remember { mutableStateOf("") }

    val items = remember {
        listOf(
            Item("Процесор", 1.0, 15000.0),
            Item("Відеокарта", 2.5, 30000.0),
            Item("Монітор", 5.0, 10000.0),
            Item("Ноутбук", 3.0, 40000.0)
        )
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Рівень 4: Задача про рюкзак", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Доступні речі:", fontWeight = FontWeight.SemiBold)
            items.forEach {
                Text("${it.name}: ${it.weight}кг, ${it.value}₴", style = MaterialTheme.typography.bodySmall)
            }
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = capacityStr,
                onValueChange = { capacityStr = it },
                label = { Text("Місткість рюкзака (кг)") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    val capacity = capacityStr.toDoubleOrNull() ?: 0.0
                    val sortedItems = items.sortedByDescending { it.value / it.weight }

                    var currCap = capacity
                    var totalValue = 0.0
                    var takenItems = mutableListOf<String>()

                    for (item in sortedItems) {
                        if (currCap >= item.weight) {
                            currCap -= item.weight
                            totalValue += item.value
                            takenItems.add(item.name)
                        }
                    }

                    result = "Взято: ${takenItems.joinToString(", ")}\nЦінність: ${totalValue.toInt()} ₴\nЗалишок місця: $currCap кг"
                },
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text("Розрахувати (Дискретний алгоритм)")
            }
            if (result.isNotEmpty()) {
                Text(result, modifier = Modifier.padding(top = 8.dp), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
        }
    }
}