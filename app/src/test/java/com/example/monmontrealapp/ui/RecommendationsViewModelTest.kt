package com.example.monmontrealapp.ui

import com.example.monmontrealapp.model.Category
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RecommendationsViewModelTest {

    @Test
    fun choisirParcs_laListeNeContientQueDesParcs(){
        val viewModel = RecommendationsViewModel()

        viewModel.pickCategoryAndFilterRecommendationsList(Category.PARC)

        val liste = viewModel.uiState.value.recommendationsList
        assertTrue(liste.isNotEmpty())
        assertTrue(liste.all { it.category == Category.PARC})
    }

    @Test
    fun choisirParcs_laCategorieCouranteEstParcs(){
        val viewModel = RecommendationsViewModel()

        viewModel.pickCategoryAndFilterRecommendationsList(Category.PARC)

        assertEquals(Category.PARC, viewModel.uiState.value.currentCategory)
    }

    @Test
    fun choisirParcs_laRecommendationCouranteEstUnParc(){
        val viewModel = RecommendationsViewModel()

        viewModel.pickCategoryAndFilterRecommendationsList(Category.PARC)

        assertEquals(Category.PARC, viewModel.uiState.value.currentRecommendation.category)
    }
}