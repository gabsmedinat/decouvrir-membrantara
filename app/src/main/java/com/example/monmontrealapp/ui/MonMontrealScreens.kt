package com.example.monmontrealapp.ui.theme

import android.graphics.Paint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.monmontrealapp.R
import com.example.monmontrealapp.data.RecommendationsDataProvider
import com.example.monmontrealapp.data.RecommendationsDataProvider.getRecommendationData
import com.example.monmontrealapp.model.Recommendation
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.toLowerCase
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.monmontrealapp.model.Category
import com.example.monmontrealapp.ui.RecommendationsViewModel
import com.example.monmontrealapp.utils.RecommendationContentType
import com.example.monmontrealapp.BuildConfig
import android.util.Log
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.request.ImageRequest
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll


// Écran principal (Executé depuis MainActivity)
@Composable
fun MonMontrealApp(
    navController: NavHostController = rememberNavController(),
    isHorizontal: Boolean = LocalConfiguration.current.screenWidthDp >= 600     // Pour l'orientation de l'écran - LocalConfiguration donne la largeur exacte en dp et c'est plus simple de calculer la taille d'écran si la consigne est de séparer deux tailles

){
    // Déclarations et gestions
    val viewModel: RecommendationsViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    // Navigation
    val backStackEntry by navController.currentBackStackEntryAsState()  //
    val isHome = backStackEntry?.destination?.route == RecommendationContentType.HomeMode.name


    // Visuel
    Scaffold(
        topBar = {
                MonMontrealTopBar(
                    isCategoryChosen = !isHome,
                    currentCategory = uiState.currentCategory,
                    onBtnReturnClicked = { navController.popBackStack() }
                )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = RecommendationContentType.HomeMode.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            // NAVIGATION : HOME MODE
            composable(RecommendationContentType.HomeMode.name) {
                HomepageCategoryGrid(
                    listeCategories = listOf(Category.CAFE, Category.RESTAURANT, Category.PARC, Category.MUSEE),
                    contentPadding = PaddingValues(0.dp),
                    onPickCategory = { category ->
                        viewModel.pickCategoryAndFilterRecommendationsList(category)
            // Ici c'est le rol de ma navigation: J'affiche une variable selon le type d'écran
                        val ecranProchain = if(isHorizontal) RecommendationContentType.ListAndDetailMode
                                            else RecommendationContentType.ListMode
                        navController.navigate(ecranProchain.name)
                    }
                )
            }

            // NAVIGATION: LIST MODE
            // Si téléphone : J'affiche la liste seule (sans détails)
            composable(RecommendationContentType.ListMode.name) {
                RecommendationsListe(
                    recommendations = uiState.recommendationsList,
                    isCategoryChosen = true,
                    onClick = { recommendation ->
                        viewModel.updateCurrentRecommendation(recommendation)
                        navController.navigate(RecommendationContentType.ListAndDetailMode.name)
                    },
                    onPickCategory = { viewModel.pickCategoryAndFilterRecommendationsList(it) }
                )
            }

            // NAVIGATION: LIST MODE + DETAIL MODE
            /* Si tablette : J'affiche donc la liste + les détails côté à côté.
               Si téléphone: Détails tous seuls
             */
            composable(RecommendationContentType.ListAndDetailMode.name) {
                if(isHorizontal){
                    Row(modifier = Modifier.fillMaxSize()){
                        RecommendationsListe(
                            recommendations = uiState.recommendationsList,
                            isCategoryChosen = true,
                            onClick = { viewModel.updateCurrentRecommendation(it) },
                            onPickCategory = {},
//                            modifier = Modifier.weight(1f)
                            modifier = Modifier.fillMaxWidth(0.4f)
                        )
                        RecommendationsDetail(
                            recommendation = uiState.currentRecommendation,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }else{
                    RecommendationsDetail(recommendation = uiState.currentRecommendation)
                }
            }
        }
        }
    }




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MonMontrealTopBar(
    onBtnReturnClicked: () -> Unit,
    currentCategory: Category,
    isCategoryChosen: Boolean,
    modifier: Modifier = Modifier
) {

    val containerColor = if (isCategoryChosen) {
        colorResource(R.color.top_header_bg_color)
    } else {
        colorResource(R.color.header_bg_color)
    }

    val colorsTopBar = TopAppBarDefaults.topAppBarColors(
        containerColor = containerColor,
        titleContentColor = colorResource(R.color.header_text_color)
    )

    val styleTopBar = if (isCategoryChosen) {
        MaterialTheme.typography.titleMedium
    } else {
        MaterialTheme.typography.titleLarge
    }

    val textTopBar = if (isCategoryChosen){
        stringResource(R.string.top_header_title)
    } else {
        stringResource(R.string.top_header_title_home)
    }

    Column() {
        TopAppBar(
            title = {
                Text(
                    text = textTopBar,
                    style = styleTopBar
                )
            },
            colors = colorsTopBar,
            modifier = modifier

        )
        Surface(
            color = colorResource(R.color.header_bg_color) ,
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
        ) {
            // TEXTE RÉCUPÉRÉ DEPUIS MON TEXT BAR
            var query by remember { mutableStateOf("") }

            if (isCategoryChosen) {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = modifier.padding(start = 8.dp)
                ){

                    if(isCategoryChosen){
                        IconButton(
                            onClick = { onBtnReturnClicked() }
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.icone_retour),
                                contentDescription = null,
                                tint = colorResource(R.color.item_bg_color),
                                modifier = modifier
                                    .size(30.dp)
                            )
                        }
                    }
                    Text(
                        text = stringResource(currentCategory.labelResId),
                        style = MaterialTheme.typography.titleLarge,
                        color = colorResource(R.color.header_text_color),
                        modifier = Modifier.padding(vertical = 16.dp, horizontal = 8.dp)
                    )
                    Icon(
                        painter = painterResource(currentCategory.iconResId),
                        contentDescription = null,
                        tint = colorResource(R.color.header_text_color),
                        modifier = modifier
                            .size(38.dp)
                    )
                }
            } else {
                TextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Rechercher...") },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.icone_recherche),
                            contentDescription = null,
                            modifier = Modifier.padding(vertical = 12.dp, horizontal = 18.dp)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = colorResource(R.color.top_header_bg_color),
                        unfocusedContainerColor = colorResource(R.color.top_header_bg_color),
                        focusedTextColor = colorResource(R.color.search_bar_text_color),
                        unfocusedTextColor = colorResource(R.color.search_bar_text_color),
                        focusedPlaceholderColor = colorResource(R.color.search_bar_text_color),
                        unfocusedPlaceholderColor = colorResource(R.color.search_bar_text_color),
                        focusedLeadingIconColor = colorResource(R.color.search_bar_text_color),
                        unfocusedLeadingIconColor = colorResource(R.color.search_bar_text_color),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        cursorColor = colorResource(R.color.search_bar_text_color)
                    ),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, top = 4.dp, end = 16.dp, bottom = 8.dp)
                )
            }

        }
    }
}

/**
 * Vue LazyColumn (Liste) avec tous les endroits d'une telle catégorie
 * */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecommendationsListe(
    recommendations: List<Recommendation>,
    isCategoryChosen: Boolean,
    onClick: (Recommendation) -> Unit,  // Monter un niveau hissant la variable
    onPickCategory: (Category) -> Unit,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    modifier: Modifier = Modifier
){
    if(isCategoryChosen){
        LazyColumn(
            modifier = modifier,
            contentPadding = contentPadding
        ) {
            items(recommendations){ item ->
                RecommendationElement(
                    item,
                    onRecommendationClick = onClick // Monter un niveau en tant que nom de méthode
                )
            }
        }
    }else{
        HomepageCategoryGrid(
            listOf(
                Category.CAFE,
                Category.RESTAURANT,
                Category.PARC,
                Category.MUSEE
            ),
            contentPadding = contentPadding,
            modifier = Modifier,
            onPickCategory = onPickCategory
        )
    }

}


@Composable
fun RecommendationElement(
    item: Recommendation,
    onRecommendationClick: (Recommendation) -> Unit,
    modifier: Modifier = Modifier
        .padding(1.dp)
        .border(
            width = 1.dp,
            color = colorResource(R.color.item_text_color)
        )
){
Card(
    onClick = { onRecommendationClick(item) },
    modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(
        containerColor = colorResource(R.color.item_bg_color)
    )
){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .size(dimensionResource(R.dimen.card_height))
    ) {
        Image(
            painter = painterResource(item.imageResId),
            contentDescription = stringResource(item.nameResId),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .aspectRatio(1f)
        )

        Column(
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp, top = 8.dp)
        ){
            Text(
                text = item.category.name,
                color = colorResource(R.color.item_text_color),
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = stringResource(item.nameResId),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge,//.copy(textAlign = TextAlign.Center),
                maxLines = 1,
                autoSize = TextAutoSize.StepBased(minFontSize = 18.sp, maxFontSize = 20.sp),
                color = colorResource(R.color.item_recommendation_text_color),
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .weight(1f)
                    .padding(top = 2.dp)
            )
            Row(modifier = Modifier
                .weight(1f)
                .padding(top = 2.dp)) {
                Icon(
                    painter = painterResource(R.drawable.icone_notation),
                    contentDescription = null,
                    tint = colorResource(R.color.icon_star_color)
                )
                Text(
                    text = item.note.toString(),
                    style = MaterialTheme.typography.titleLarge,
                    color = colorResource(R.color.item_recommendation_text_color),
                    fontWeight = FontWeight.Bold

                )
            }
            Spacer(modifier.weight(1f))
        }
        }
    }
}

/**
 * Vue Détails
 * */
@Composable
fun RecommendationsDetail(
    contentPadding: PaddingValues = PaddingValues(0.dp),
    recommendation: Recommendation,
    modifier : Modifier = Modifier
){
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())              //
            .padding(contentPadding)
            .background(colorResource(R.color.item_bg_color))
    ) {
        Image(
            painterResource(recommendation.imageResId),
            contentDescription = stringResource(recommendation.nameResId),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
                .height(200.dp)
        )
        //Spacer(modifier = Modifier.weight(1f))
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            thickness = 1.dp,
            color = colorResource(R.color.item_text_color)
        )
        Text(
            text = stringResource(recommendation.nameResId),
            style = MaterialTheme.typography.titleLarge.copy(
                fontSize = 30.sp
            ),
            maxLines = 1,
            autoSize = TextAutoSize.StepBased(minFontSize = 30.sp, maxFontSize = 38.sp),
            modifier = Modifier.padding(start = 12.dp, end = 12.dp)
        )
        Row(
            modifier = Modifier
                .padding(start = 12.dp)
        ){
            Text(
                text = recommendation.category.toString(),
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 24.sp),
                color = colorResource(R.color.item_recommendation_text_color),
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 4.dp)
            )

            Text(
                text = "• MEMBRANTARA",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 24.sp),
                color = colorResource(R.color.item_recommendation_text_color),
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 4.dp)
            )
        }
        Row(
            modifier = Modifier
                .padding(start = 12.dp)
        ){
            Icon(
                painter = painterResource(R.drawable.icone_notation),
                contentDescription = null,
                tint = colorResource(R.color.icon_star_color),
            )
            Text(
                text = recommendation.note.toString(),
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 40.sp),
                color = colorResource(R.color.item_recommendation_text_color),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 4.dp)
            )
        }
        Text(
            text = recommendation.description,
            modifier = Modifier.padding(horizontal = 12.dp,vertical=8.dp)
        )
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            thickness = 1.dp,
            color = colorResource(R.color.item_text_color)
        )

        // API Maps
        CarteLieu(lat = recommendation.positionLat, lng = recommendation.positionLon)

    }
}


// Composable du menu initiale (Affichage des catégories disponibles)
@Composable
fun HomepageCategoryGrid(
    listeCategories: List<Category>,
    contentPadding: PaddingValues,
    onPickCategory: (Category) -> Unit,
    modifier: Modifier = Modifier
){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .padding(contentPadding)
    ){
        Text(
            text = stringResource(R.string.choix_categorie_string),
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(top = 12.dp )
        )
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 160.dp),     // Cette ligne de code est importante pour faire la différence entre écrans
            modifier = Modifier.weight(1f)
        ) {
            items(listeCategories){ categorie ->
                ElevatedCard(
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 20.dp
                    ),
                    onClick = { onPickCategory(categorie) },
                    modifier = Modifier.padding(12.dp),
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(categorie.imageResId),
                            contentDescription = stringResource(categorie.labelResId),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .padding(12.dp)
                                .fillMaxWidth()
                                .height(200.dp)
                        )
                        Text(
                            text = stringResource(categorie.labelResId),
                            style = MaterialTheme.typography.titleLarge.copy(
                                color = colorResource(R.color.top_header_bg_color),
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }
        }

        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            thickness = 1.dp,
            color = colorResource(R.color.item_text_color)
        )
        Spacer(modifier)
    }
}


@Composable
fun CarteLieu(lat: Double, lng: Double, modifier: Modifier = Modifier) {
    // Doc: https://docs.mapbox.com/api/maps/static-images/   pour le API
    // https://coil-kt.github.io/coil/compose/                pour coil
    val url = "https://api.mapbox.com/styles/v1/mapbox/streets-v12/static/" +
            "pin-s+e0533a($lng,$lat)/$lng,$lat,15/600x300@2x" +
            "?access_token=${BuildConfig.MAPBOX_TOKEN}"

    // Modèle (coil - ImageRequest)
    val request = ImageRequest.Builder(LocalContext.current)
        .data(url)
        .crossfade(true)
        .build()

    AsyncImage(
        model = request,
        contentDescription = "Carte pointant le lieu",
        contentScale = ContentScale.Crop,
        onError = { Log.e("CarteLieu", "Error: ${it.result.throwable}") },
        placeholder = painterResource(R.drawable.loading_img),
        modifier = modifier
            .fillMaxWidth()
            .height(300.dp)
            .clip(RoundedCornerShape(12.dp))
    )
}

@Preview(showBackground = true, device = "id:pixel_5")
@Composable
fun PreviewElement(){
    MonMontrealAppTheme{
        MonMontrealApp()
    }
}