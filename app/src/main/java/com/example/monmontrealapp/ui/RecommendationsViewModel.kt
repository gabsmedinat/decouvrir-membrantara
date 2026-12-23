package com.example.monmontrealapp.ui

import androidx.lifecycle.ViewModel
import com.example.monmontrealapp.data.RecommendationsDataProvider
import com.example.monmontrealapp.model.Category
import com.example.monmontrealapp.model.Recommendation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class RecommendationsViewModel : ViewModel() {

    // Accès privé pour la MODIFICATION (MutableStateFlow)
    private val _uiState = MutableStateFlow(
        RecommendationsUiState(
            recommendationsList = RecommendationsDataProvider.getRecommendationData(),
            currentRecommendation = RecommendationsDataProvider.getRecommendationData().getOrElse(0){
                RecommendationsDataProvider.firstRecommendation
            }
        )
    )

    // Variable d'accès en LECTURE à la liste d'elements (StateFlow)
    val uiState: StateFlow<RecommendationsUiState> = _uiState

    // MÉTHODES DE GESTION DE L'ÉTAT DE

    fun pickCategoryAndFilterRecommendationsList(category: Category){
        _uiState.update { state ->
            val filtree = RecommendationsDataProvider.getRecommendationData()
                .filter { item -> item.category == category }

            state.copy(
                isCategoryChosen = true,
                currentCategory = category,
                recommendationsList = filtree,
                currentRecommendation = filtree.getOrElse(0) { state.currentRecommendation }
            )
        }
    }

    fun returnToHome(){
        _uiState.update {
            it.copy(isCategoryChosen = false)
        }
    }

    fun updateCurrentRecommendation(nextRecommendation: Recommendation){
        _uiState.update { it.copy(currentRecommendation = nextRecommendation) }
    }

    /* Remarque: Cest deux méthodes je les ai prévues dans la conception afin de gèrer le changement des écrans selon l'état. D'ailleurs ca marchait, car je
    * l'implémantait avec des if/else qui géraient tout. Mais l'utilisation du NavHost les a rendues innécessaires. */
    fun navigateToListView(){
        _uiState.update { it.copy(isShowingListPage = true) }
    }

    fun navigateToDetailsView(){
        _uiState.update { it.copy(isShowingListPage = false) }
    }


}