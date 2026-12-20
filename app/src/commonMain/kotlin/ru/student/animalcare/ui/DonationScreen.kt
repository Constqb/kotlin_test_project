package ru.student.animalcare.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import ru.student.animalcare.model.Animal
import ru.student.animalcare.model.SubscriptionPlan

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DonationScreen(
    animal: Animal,
    plans: List<SubscriptionPlan>,
    onBack: () -> Unit,
    onConfirm: (SubscriptionPlan) -> Unit,
) {
    var selectedPlan by remember { mutableStateOf(plans.first()) }
    var donationAmount by remember { mutableStateOf("") }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Опека: ${animal.name}") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("← Назад") }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)
        ) {
            Text("Выберите план подписки", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            plans.forEach { plan ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selectedPlan = plan }
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selectedPlan == plan,
                        onClick = { selectedPlan = plan }
                    )
                    Spacer(Modifier.width(8.dp))
                    Column(Modifier.weight(1f)) {
                        Text(plan.title, style = MaterialTheme.typography.bodyLarge)
                        Text("${plan.months} мес · скидка ${plan.discountPercent}%", style = MaterialTheme.typography.bodySmall)
                    }
                    Text("${plan.totalFor(animal.monthlyCost).toInt()} ₽", style = MaterialTheme.typography.bodyLarge)
                }
            }
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = { onConfirm(selectedPlan) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Оформить подписку за ${selectedPlan.totalFor(animal.monthlyCost).toInt()} ₽")
            }
            HorizontalDivider(Modifier.padding(vertical = 16.dp))
            Text("Разовый донат", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = donationAmount,
                onValueChange = { donationAmount = it },
                label = { Text("Сумма, ₽") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    scope.launch {
                        val msg = if (donationAmount.isBlank()) {
                            "Введите сумму доната"
                        } else {
                            "Донат на ${donationAmount} ₽ отправлен (заглушка)"
                        }
                        snackbarHostState.showSnackbar(msg)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Отправить донат")
            }
        }
    }
}
