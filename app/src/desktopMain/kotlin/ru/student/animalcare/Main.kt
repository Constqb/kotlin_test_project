package ru.student.animalcare

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import ru.student.animalcare.data.Repository
import ru.student.animalcare.model.Sponsorship
import ru.student.animalcare.ui.*

/** Экраны приложения. */
sealed interface Screen {
    data object Catalog : Screen
    data class AnimalDetails(val id: Int) : Screen
    data object Profile : Screen
    data class Donate(val id: Int) : Screen
}

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Опека над животными",
    ) {
        App()
    }
}

@Composable
fun App() {
    val user = remember { mutableStateOf(Repository.defaultUser) }
    val sponsorships = remember { mutableStateListOf<Sponsorship>() }
    var screen by remember { mutableStateOf<Screen>(Screen.Catalog) }

    MaterialTheme {
        when (val s = screen) {
            Screen.Catalog -> AnimalCatalogScreen(
                animals = Repository.animals,
                onOpenAnimal = { screen = Screen.AnimalDetails(it) },
                onOpenProfile = { screen = Screen.Profile },
            )
            is Screen.AnimalDetails -> {
                val animal = Repository.animals.first { it.id == s.id }
                AnimalProfileScreen(
                    animal = animal,
                    onBack = { screen = Screen.Catalog },
                    onDonate = { screen = Screen.Donate(s.id) },
                )
            }
            Screen.Profile -> UserProfileScreen(
                user = user.value,
                sponsorships = sponsorships,
                onBack = { screen = Screen.Catalog },
            )
            is Screen.Donate -> {
                val animal = Repository.animals.first { it.id == s.id }
                DonationScreen(
                    animal = animal,
                    plans = Repository.plans,
                    onBack = { screen = Screen.AnimalDetails(s.id) },
                    onConfirm = { plan ->
                        user.value = user.value.copy(balance = user.value.balance - plan.totalFor(animal.monthlyCost))
                        sponsorships.add(Sponsorship(animal, plan))
                        screen = Screen.Profile
                    },
                )
            }
        }
    }
}
