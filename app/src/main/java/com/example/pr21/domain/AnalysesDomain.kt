package com.example.pr21.domain

data class AnalysisItem(
    val title: String,
    val category: String,
    val time: String,
    val price: String,
    val description: String,
    val popular: Boolean = false
)

val analysisCategories: List<String> = listOf("Популярные", "COVID", "Комплексы", "Гормоны", "Витамины")

val allAnalyses: List<AnalysisItem> = listOf(
    AnalysisItem("Общий анализ крови", "Популярные", "1 день", "450 ₽", "Базовая оценка состояния организма", true),
    AnalysisItem("Биохимия крови", "Популярные", "1-2 дня", "1 250 ₽", "Печень, почки, белки, глюкоза", true),
    AnalysisItem("Общий анализ мочи", "Популярные", "1 день", "390 ₽", "Скрининг мочевыделительной системы", true),
    AnalysisItem("ПЦР на COVID-19", "COVID", "24 часа", "1 600 ₽", "Выявление активной инфекции"),
    AnalysisItem("Антитела IgG/IgM", "COVID", "1 день", "1 100 ₽", "Проверка иммунного ответа"),
    AnalysisItem("Комплекс Check-up", "Комплексы", "2 дня", "3 900 ₽", "Расширенная программа обследования", true),
    AnalysisItem("Аллергопанель", "Комплексы", "3 дня", "4 500 ₽", "Частые бытовые и пищевые аллергены"),
    AnalysisItem("ТТГ", "Гормоны", "1 день", "620 ₽", "Главный показатель функции щитовидной железы"),
    AnalysisItem("Т3 и Т4 свободные", "Гормоны", "1 день", "1 180 ₽", "Уточнение гормонального профиля"),
    AnalysisItem("Витамин D", "Витамины", "1 день", "1 350 ₽", "Контроль дефицита витамина D"),
    AnalysisItem("Витамин B12", "Витамины", "1 день", "990 ₽", "Оценка дефицита витамина B12")
)

fun filterAnalyses(
    items: List<AnalysisItem>,
    selectedCategory: String,
    query: String,
    onlyPopular: Boolean,
    sortByPrice: Boolean
): List<AnalysisItem> {
    val queryNormalized = query.trim().lowercase()
    val base = items.asSequence()
        .filter { it.category == selectedCategory }
        .filter { !onlyPopular || it.popular }
        .filter {
            if (queryNormalized.isBlank()) true
            else (it.title + " " + it.description).lowercase().contains(queryNormalized)
        }

    val list = base.toList()
    if (!sortByPrice) return list
    return list.sortedBy { priceToRubles(it.price) }
}

fun priceToRubles(price: String): Int {
    val digits = price.filter { it.isDigit() }
    return digits.toIntOrNull() ?: Int.MAX_VALUE
}

