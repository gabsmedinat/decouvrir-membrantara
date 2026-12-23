# Découvrir Membrantara

Application Android qui recommande des cafés, des musées, des parcs et des restaurants de **Membrantara**, une ville fictive inspirée de l'Amérique Centrale. Les noms des lieux sont inventés. Si certains coïncident avec des établissements réels, c'est une pure coïncidence.

Projet réalisé avec Kotlin et Jetpack Compose.

## Captures d'écran

| Accueil | Liste des cafés | Fiche d'un café |
|:---:|:---:|:---:|
| ![Accueil](docs/MenuCategories.png) | ![Liste](docs/MenuRecommendations.png) | ![Fiche café](docs/Recommendation.png) |


## Fonctionnalités

- Choix d'une catégorie : cafés, parcs, musées ou restaurants.
- Liste des lieux de la catégorie choisie.
- Fiche détaillée avec la description, la note, une image et une carte statique.
- Indication des lieux où les animaux sont acceptés.

## Technologies

- Kotlin
- Jetpack Compose et Material 3
- Navigation Compose
- ViewModel et StateFlow
- Coil pour le chargement des images
- API Mapbox Static Images pour la carte

## Prérequis

- Android Studio, version récente
- SDK Android 37 (`compileSdk`)
- Un token Mapbox (les tokens publics commencent par `pk.`)

## Installation

1. Clone le dépôt :

   ```bash
   git clone https://github.com/gabsmedinat/decouvrir-membrantara.git
   ```

2. Crée un fichier `local.properties` à la racine du projet et ajoute ton token :

   ```properties
   MAPBOX_TOKEN=pk.ton_token
   ```

   Ce fichier n'est pas inclut et ne doit jamais être publié. Android Studio y ajoute aussi automatiquement la ligne `sdk.dir`.

3. Ouvre le projet dans Android Studio, attends la synchronisation de Gradle, puis lance l'application sur un émulateur ou un appareil.

## Tests

```bash
./gradlew test                  # tests unitaires
./gradlew connectedAndroidTest  # tests d'interface (nécessite un émulateur ou un appareil)
```

## Structure du projet

```
app/src/main/java/com/example/monmontrealapp/
├── data/      RecommendationsDataProvider : les données des lieux
├── model/     Category et Recommendation
├── ui/        écrans Compose, ViewModel et état de l'interface
│   └── theme/ couleurs, typographie et thème
└── utils/     utilitaires
```

Les noms des lieux se trouvent dans `res/values/strings.xml` et les images dans `res/drawable/`.

## Limites connues

- Les notes affichées sont des valeurs de démonstration, pas des évaluations réelles.
- Les coordonnées servent uniquement à placer la carte. Elles ne représentent pas la position réelle des lieux.

## Droits d'auteur

Le nom « Découvrir Membrantara », ainsi que le design visuel de l'application (couleurs, mise en page, icônes et identité graphique), sont la propriété exclusive de l'auteur. Ils ne peuvent pas être réutilisés, modifiés ou distribués sans autorisation écrite préalable.

Le code source est publié à des fins de consultation et d'apprentissage. Aucune licence de réutilisation n'est accordée à ce stade.