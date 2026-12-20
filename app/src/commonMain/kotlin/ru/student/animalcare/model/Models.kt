package ru.student.animalcare.model

/** Животное, доступное для опеки. */
data class Animal(
    val id: Int,
    val name: String,
    val species: String,
    val kind: String,
    val age: Int,
    val emoji: String,
    val description: String,
    val monthlyCost: Double,
)

/** Тип подписки. */
enum class PlanType { MONTH, QUARTER, YEAR }

/** План подписки (заглушка платёжного механизма). */
data class SubscriptionPlan(
    val type: PlanType,
    val title: String,
    val months: Int,
    val discountPercent: Int,
) {
    /** Полная стоимость с учётом скидки. */
    fun totalFor(monthlyCost: Double): Double {
        val base = monthlyCost * months
        return base * (1 - discountPercent / 100.0)
    }
}

/** Запись об опеке пользователя. */
data class Sponsorship(
    val animal: Animal,
    val plan: SubscriptionPlan,
)

/** Профиль пользователя. */
data class User(
    val name: String,
    val email: String,
    val balance: Double,
)
