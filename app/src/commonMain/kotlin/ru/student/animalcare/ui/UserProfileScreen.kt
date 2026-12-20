package ru.student.animalcare.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.student.animalcare.model.Sponsorship
import ru.student.animalcare.model.User

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserProfileScreen(
    user: User,
    sponsorships: List<Sponsorship>,
    onBack: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Профиль пользователя") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("← Назад") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)
        ) {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(user.name, style = MaterialTheme.typography.titleLarge)
                    Text(user.email, style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(8.dp))
                    Text("Баланс: ${user.balance.toInt()} ₽", style = MaterialTheme.typography.titleMedium)
                }
            }
            Spacer(Modifier.height(16.dp))
            Text("Мои опекаемые животные", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            if (sponsorships.isEmpty()) {
                Text("Вы пока никого не опекаете.", style = MaterialTheme.typography.bodyMedium)
            } else {
                sponsorships.forEach { s ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(s.animal.emoji, fontSize = 28.sp)
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(s.animal.name, style = MaterialTheme.typography.bodyLarge)
                                Text(s.plan.title, style = MaterialTheme.typography.bodySmall)
                            }
                            Text("${s.plan.totalFor(s.animal.monthlyCost).toInt()} ₽", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
