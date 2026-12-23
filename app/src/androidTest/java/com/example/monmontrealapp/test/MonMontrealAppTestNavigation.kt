@file:Suppress("DEPRECATION")

package com.example.monmontrealapp.test
import androidx.activity.ComponentActivity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import assertCurrentRouteName
import com.example.monmontrealapp.ui.theme.MonMontrealApp
import com.example.monmontrealapp.utils.RecommendationContentType
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class MonMontrealAppNavHostTest {

    // Préparation de l'environnement pour effectuer des tests
    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private lateinit var navController: TestNavHostController


    fun lancerApp(isHorizontal : Boolean) {
        composeTestRule.setContent {
            navController = TestNavHostController(LocalContext.current).apply {
                navigatorProvider.addNavigator(ComposeNavigator())
            }
            MonMontrealApp(navController = navController, isHorizontal = isHorizontal)     // Appel de la fonction principale
        }
    }

    @Test
    fun monMontrealAppNavHost_PremiereDestination() {
        lancerApp(false)

        navController.assertCurrentRouteName(RecommendationContentType.HomeMode.name)
    }


    @Test
    fun modeTelephone_choisirCafes_afficheEcranListe(){
        lancerApp(false)

        composeTestRule.onNodeWithText("Cafés").performClick()  // Effectue un click d'abord

        navController.assertCurrentRouteName(RecommendationContentType.ListMode.name) // Vérifie si la route actuelle est celle de ListMode.name
    }

    @Test
    fun modeHorizontal_choisirCafes_afficheEcranListe(){
        lancerApp(true)

        composeTestRule.onNodeWithText("Cafés").performClick()

        navController.assertCurrentRouteName(RecommendationContentType.ListAndDetailMode.name)
    }


}