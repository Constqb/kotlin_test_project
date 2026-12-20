package ru.student.animalcare.data

import ru.student.animalcare.model.Animal
import ru.student.animalcare.model.PlanType
import ru.student.animalcare.model.SubscriptionPlan
import ru.student.animalcare.model.User

/**
 * Заглушка источника данных.
 * В реальном приложении данные загружаются с сервера (REST API) и хранятся в БД.
 */
object Repository {

    val plans = listOf(
        SubscriptionPlan(PlanType.MONTH, "На месяц", 1, 0),
        SubscriptionPlan(PlanType.QUARTER, "На квартал", 3, 5),
        SubscriptionPlan(PlanType.YEAR, "На год", 12, 15),
    )

    val animals = listOf(
        Animal(
            id = 1,
            name = "Амур",
            species = "Амурский тигр",
            kind = "Хищник",
            age = 5,
            emoji = "🐯",
            description = "Амурский тигр — самый крупный представитель семейства кошачьих. В дикой природе осталось менее 600 особей, вид нуждается в охране.",
            monthlyCost = 1500.0,
        ),
        Animal(
            id = 2,
            name = "Снежок",
            species = "Белый медведь",
            kind = "Хищник",
            age = 8,
            emoji = "🐻",
            description = "Белый медведь — обитатель Арктики. Таяние льдов сокращает ареал обитания, поэтому животному требуется помощь.",
            monthlyCost = 1800.0,
        ),
        Animal(
            id = 3,
            name = "Рокки",
            species = "Калифорнийский морской лев",
            kind = "Морское млекопитающее",
            age = 6,
            emoji = "🦭",
            description = "Морской лев — подвижное и общительное животное. Опека помогает покрыть расходы на рыбу и уход.",
            monthlyCost = 1200.0,
        ),
        Animal(
            id = 4,
            name = "Кеша",
            species = "Белоголовый орлан",
            kind = "Птица",
            age = 4,
            emoji = "🦅",
            description = "Белоголовый орлан — крупная хищная птица. Нуждается в просторном вольере и специальном корме.",
            monthlyCost = 900.0,
        ),
        Animal(
            id = 5,
            name = "Лотти",
            species = "Азиатский слон",
            kind = "Млекопитающее",
            age = 12,
            emoji = "🐘",
            description = "Азиатский слон — умное и социальное животное. Содержание слона требует значительных ресурсов.",
            monthlyCost = 3000.0,
        ),
        Animal(
            id = 6,
            name = "Панда",
            species = "Большая панда",
            kind = "Млекопитающее",
            age = 3,
            emoji = "🐼",
            description = "Большая панда питается преимущественно бамбуком. Это редкий и уязвимый вид.",
            monthlyCost = 2200.0,
        ),
    )

    val defaultUser = User(
        name = "Анна Иванова",
        email = "anna.ivanova@mail.ru",
        balance = 12000.0,
    )
}
