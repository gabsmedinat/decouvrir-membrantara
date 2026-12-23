package com.example.monmontrealapp.ui

import com.example.monmontrealapp.data.RecommendationsDataProvider
import com.example.monmontrealapp.model.Category
import com.example.monmontrealapp.model.Recommendation

data class RecommendationsUiState(
    val recommendationsList: List<Recommendation> = emptyList(),
    val currentRecommendation: Recommendation = RecommendationsDataProvider.firstRecommendation,
    val isShowingListPage: Boolean = false,             // Par défault il doit être false
    val isCategoryChosen: Boolean = false,               // Par défaut il doit être False
    val currentCategory: Category = Category.CAFE
)
