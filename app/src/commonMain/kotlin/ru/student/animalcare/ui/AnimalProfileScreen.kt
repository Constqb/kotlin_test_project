package ru.student.animalcare.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.student.animalcare.model.Animal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimalProfileScreen(
    animal: Animal,
    onBack: () -> Unit,
    onDonate: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(animal.name) },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("← Назад") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)
        ) {
            Text(
                animal.emoji,
                fontSize = 80.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(16.dp))
            Text(animal.species, style = MaterialTheme.typography.headlineSmall)
            Text("Вид: ${animal.kind} · Возраст: ${animal.age} лет", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(12.dp))
            Text(animal.description, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(24.dp))
            Text("Стоимость опеки: ${animal.monthlyCost.toInt()} ₽/мес", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(16.dp))
            Button(onClick = onDonate, modifier = Modifier.fillMaxWidth()) {
                Text("Опекать животное")
            }
        }
    }
}
