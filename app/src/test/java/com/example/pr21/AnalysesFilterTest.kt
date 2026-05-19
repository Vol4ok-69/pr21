package com.example.pr21

import com.example.pr21.ui.screens.filterAnalyses
import com.example.pr21.ui.screens.priceToRubles
import com.example.pr21.ui.screens.analyses
import com.example.pr21.ui.screens.categories
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AnalysesFilterTest {
    @Test
    fun priceToRubles_parsesDigits() {
        assertEquals(1250, priceToRubles("1 250 ₽"))
        assertEquals(450, priceToRubles("450 ₽"))
    }

    @Test
    fun filterAnalyses_filtersByCategoryAndQueryAndSorts() {
        val filtered = filterAnalyses(
            items = analyses,
            selectedCategory = categories.first(),
            query = "анализ",
            onlyPopular = false,
            sortByPrice = true
        )

        assertTrue(filtered.isNotEmpty())
        assertTrue(filtered.all { it.category == categories.first() })
        assertTrue(filtered.zipWithNext().all { (a, b) -> priceToRubles(a.price) <= priceToRubles(b.price) })
    }
}

