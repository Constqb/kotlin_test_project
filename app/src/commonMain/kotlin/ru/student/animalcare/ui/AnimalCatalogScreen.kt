package ru.student.animalcare.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.student.animalcare.model.Animal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimalCatalogScreen(
    animals: List<Animal>,
    onOpenAnimal: (Int) -> Unit,
    onOpenProfile: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Каталог животных") },
                actions = {
                    TextButton(onClick = onOpenProfile) { Text("Профиль") }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(animals, key = { it.id }) { animal ->
                AnimalCard(animal, onClick = { onOpenAnimal(animal.id) })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AnimalCard(animal: Animal, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(animal.emoji, fontSize = 40.sp)
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(animal.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(animal.species, style = MaterialTheme.typography.bodyMedium)
                Text("${animal.age} лет · ${animal.kind}", style = MaterialTheme.typography.bodySmall)
                Text("${animal.monthlyCost.toInt()} ₽/мес", style = MaterialTheme.typography.bodySmall)
            }
            Button(onClick = onClick) { Text("Подробнее") }
        }
    }
}
