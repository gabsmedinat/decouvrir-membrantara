package com.example.monmontrealapp.data

import com.example.monmontrealapp.R
import com.example.monmontrealapp.model.Category
import com.example.monmontrealapp.model.Recommendation

/**
 * Données des endroits recommandés
 */
object RecommendationsDataProvider {
    val firstRecommendation = getRecommendationData()[17]

    fun getRecommendationData(): List<Recommendation> {
        return listOf(
            // Cafés
            Recommendation(R.string.cafe_horizon_nord, R.drawable.categorie_cafe_1, Category.CAFE,
                "Savourez un café d'exception accompagné de merveilleux beignes artisanaux dans cet espace chaleureux et moderne, parfait pour une pause gourmande inoubliable au cœur du centre-ville.", false, 45.500844831672815, -73.55951619553021, 4.4),
            Recommendation(R.string.cafe_amalia, R.drawable.categorie_cafe_2, Category.CAFE,
                "Laissez-vous charmer par l'ambiance méditerranéenne de ce magnifique espace lumineux. C'est l'endroit idéal pour savourer de délicieuses pâtisseries et un café réconfortant entre amis.", false, 45.50070119169663, -73.57738037280696, 4.3),
            Recommendation(R.string.cafe_du_libraire, R.drawable.categorie_cafe_1, Category.CAFE,
                "Plongez dans une atmosphère littéraire apaisante. Ce refuge de quartier vous invite à déguster un excellent café tout en bouquinant dans un décor douillet et inspirant.", false, 45.541296057634305, -73.61475835931125, 4.5),
            Recommendation(R.string.cafe_morelle, R.drawable.categorie_cafe_2, Category.CAFE,
                "Situé dans un élégant hôtel, ce café vous offre des torréfactions locales exquises et des pâtisseries fines, dans un cadre sophistiqué propice à la douce détente urbaine.", false, 45.5002433914521, -73.56850351698338, 4.5),
            Recommendation(R.string.cafe_cercle_cycliste, R.drawable.categorie_cafe_1, Category.CAFE,
                "Paradis des cyclistes et amateurs de bon café, ce repaire convivial allie passion du vélo et saveurs réconfortantes. Venez partager un moment authentique et très chaleureux.", false, 45.51944411905288, -73.5726373746533, 4.6),
            Recommendation(R.string.cafe_petit_comptoir, R.drawable.categorie_cafe_2, Category.CAFE,
                "Laissez-vous séduire par la façade turquoise et le charme vintage de ce café-boutique. Savourez-y des produits locaux et de délicieuses gourmandises dans une ambiance féerique.", false, 45.49202612768481, -73.56203610156219, 4.4),
            Recommendation(R.string.cafe_leandre, R.drawable.categorie_cafe_1, Category.CAFE,
                "Retrouvez-vous dans ce bel espace lumineux et convivial. Avec son excellent café de spécialité et ses viennoiseries irrésistibles, c'est le cocon parfait pour vos matins valmontais.", false, 45.51421493149512, -73.55846356393083, 4.6),
            Recommendation(R.string.cafe_lumiere, R.drawable.categorie_cafe_2, Category.CAFE,
                "Profitez d'une atmosphère minimaliste et accueillante. Ce charmant repère urbain sert un café de spécialité onctueux, idéal pour commencer votre journée avec une douce énergie positive.", false, 45.49997301947631, -73.57042176604705, 4.7),
            Recommendation(R.string.cafe_saint_aubin, R.drawable.categorie_cafe_1, Category.CAFE,
                "Découvrez une véritable institution de la torréfaction valmontaise. L'ambiance y est vivante et les arômes envoûtants, vous promettant une expérience caféinée authentique et mémorable chaque fois.", false, 45.53231773873002, -73.62333026900254, 4.4),
            Recommendation(R.string.cafe_saint_louis_du_port, R.drawable.categorie_cafe_2, Category.CAFE,
                "Prenez une pause méritée dans ce charmant petit café de quartier. Vous y trouverez une ambiance amicale, un service attentionné et des breuvages réconfortants à souhait.", false, 45.518842520475985, -73.56813739690328, 4.0),
            Recommendation(R.string.cafe_tamarin, R.drawable.categorie_cafe_1, Category.CAFE,
                "Admirez l'architecture spectaculaire ornée de plantes suspendues. Ce café emblématique du Vieux-Valmont offre une ambiance vibrante, parfaite pour un brunch ou un délicieux café d'après-midi.", false, 45.501675311554315, -73.57018769934436, 4.4),
            Recommendation(R.string.cafe_serenite, R.drawable.categorie_cafe_2, Category.CAFE,
                "Comme son nom l'indique, c'est le havre de paix idéal pour se ressourcer. Profitez d'un merveilleux moment de douceur avec une excellente tasse de café bien chaud.", false, 45.50960929495614, -73.56472888504265, 4.4),
            Recommendation(R.string.cafe_vallora, R.drawable.categorie_cafe_1, Category.CAFE,
                "Un lieu de rassemblement unique au charme fou. Installez-vous confortablement avec un bon café fumant et laissez-vous envelopper par l'atmosphère amicale et décontractée du quartier.", false, 45.481169439967566, -73.57833608671629, 4.5),

            // Musées
            Recommendation(R.string.musee_arts_seraphin, R.drawable.categorie_musee, Category.MUSEE,
                "Émerveillez-vous devant des collections d'art exceptionnelles venues du monde entier. Ce musée incontournable vous promet un voyage culturel fascinant à travers les époques et les styles.", false, 45.49854959192754, -73.57951546830321, 4.7),
            Recommendation(R.string.musee_oasis_verte, R.drawable.categorie_musee, Category.MUSEE,
                "Explorez ce chef-d'œuvre architectural unique dédié à l'environnement. Situé au cœur du parc des Îles, il offre des expositions immersives captivantes pour toute la famille, été comme hiver.", false, 45.5140662102974, -73.53136301820032, 4.3),
            Recommendation(R.string.musee_chateau_valmorin, R.drawable.categorie_musee, Category.MUSEE,
                "Voyagez dans le temps en visitant cette magnifique résidence historique du Vieux-Valmont. Ses jardins enchanteurs et ses expositions vous feront revivre la riche histoire de notre métropole.", false, 45.50877983048776, -73.55332814684576, 4.5),
            Recommendation(R.string.musee_lacombe, R.drawable.categorie_musee, Category.MUSEE,
                "Plongez au cœur de l'histoire sociale vibrante de Valmont. Ce musée chaleureux célèbre notre patrimoine fascinant à travers des photographies, des vêtements et des artefacts très précieux.", false, 45.50429680880641, -73.5734566385357, 4.4),
            Recommendation(R.string.musee_pointe_du_ruisseau, R.drawable.categorie_musee, Category.MUSEE,
                "Descendez dans les fondations mêmes de la ville. Ce musée archéologique exceptionnel vous invite à marcher sur les véritables vestiges de la naissance de Valmont, une expérience magique.", false, 45.50263850842741, -73.55416608449156, 4.6),

            // Parcs
            Recommendation(R.string.parc_bois_clair, R.drawable.categorie_parc_1, Category.PARC,
                "Évadez-vous dans ce magnifique havre de paix verdoyant. Ses plans d'eau paisibles et ses sentiers sinueux en font l'endroit rêvé pour une promenade ressourçante en nature.", false, 45.515754399706005, -73.70899330728902, 4.7),
            Recommendation(R.string.parc_cenotaphe_valmont, R.drawable.categorie_parc_2, Category.PARC,
                "Prenez un instant de contemplation solennelle dans ce square majestueux. Ses monuments historiques et ses grands arbres matures offrent un bel espace de recueillement paisible au centre-ville.", false, 45.49850677559768, -73.56900869457361, 4.8),
            Recommendation(R.string.parc_des_renards, R.drawable.categorie_parc_1, Category.PARC,
                "Profitez d'un cadre idyllique sur le mont Vert. Que ce soit pour patiner l'hiver ou pique-niquer l'été, ce joyau naturel rassemble joyeusement petits et grands au quotidien.", false, 45.49927690793494, -73.59673256738262, 4.7),
            Recommendation(R.string.parc_grand_quai_du_havre, R.drawable.categorie_parc_2, Category.PARC,
                "Flânez le long du majestueux fleuve Argent. Cet espace moderne et aéré vous offre des vues spectaculaires sur l'eau et une brise rafraîchissante absolument incroyable en été.", false, 45.50282849804932, -73.5488157052072, 4.5),
            Recommendation(R.string.parc_la_source, R.drawable.categorie_parc_1, Category.PARC,
                "Parcourez les magnifiques berges du canal Lamarre. C'est l'endroit parfait pour une longue balade à vélo ou un pique-nique romantique au coucher du soleil, bordé de belle histoire.", false, 45.48654466717035, -73.56489060288484),
            Recommendation(R.string.parc_des_chenes, R.drawable.categorie_parc_2, Category.PARC,
                "Laissez-vous charmer par ce joyau naturel du quartier du Belvédère. Avec ses grands saules pleureurs et ses sentiers animés, c'est le cœur battant de la vie de quartier valmontaise.", false, 45.52575846090023, -73.56856388610954, 4.6),
            Recommendation(R.string.parc_mont_vert, R.drawable.categorie_parc_1, Category.PARC,
                "Gravissez la montagne emblématique de notre belle ville. Ses vastes forêts et ses belvédères spectaculaires vous offrent une bouffée d'air frais et des panoramas urbains inoubliables.", false, 45.501304649990146, -73.59314334100561, 4.8),
            Recommendation(R.string.parc_square_dorval, R.drawable.categorie_parc_2, Category.PARC,
                "Détendez-vous sous les arbres centenaires de cet élégant square victorien. Une véritable oasis de verdure entourée de gratte-ciels, idéale pour dîner au soleil en toute tranquillité.", false, 45.49960707020829, -73.57098837642157, 4.5),
            Recommendation(R.string.parc_vieux_port_valmont, R.drawable.categorie_parc_1, Category.PARC,
                "Vibrez au rythme de cet espace festif bordant le fleuve. Balades en famille, grande roue et vues historiques s'y rencontrent merveilleusement pour des moments de pur bonheur.", false, 45.50769105177058, -73.5468018463707),
            Recommendation(R.string.parc_westfield, R.drawable.categorie_parc_2, Category.PARC,
                "Promenez-vous dans ce magnifique parc à l'aménagement paysager romantique. Ses cours d'eau sinueux et ses serres florales grandioses vous transporteront assurément dans un véritable conte de fées.", false, 45.481153435199644, -73.598110173373, 4.7),
            Recommendation(R.string.place_du_marche, R.drawable.categorie_parc_1, Category.PARC,
                "Admirez la splendeur de la basilique Sainte-Anne depuis cette place historique grandiose. Entourée de bâtiments majestueux, elle vibre au son des artistes de rue et des calèches.", false, 45.50480886672801, -73.55738218752067, 4.7),
            Recommendation(R.string.place_des_lumieres, R.drawable.categorie_parc_2, Category.PARC,
                "Plongez au cœur de l'effervescence culturelle valmontaise. Cette vaste place animée et ses fontaines lumineuses sont le théâtre extérieur des plus grandes célébrations joyeuses de la métropole.", false, 45.50737470049645, -73.56724898123478, 4.6),
            Recommendation(R.string.place_vauclair, R.drawable.categorie_parc_1, Category.PARC,
                "Découvrez un charmant petit square européen niché près de l'hôtel de ville. Sa magnifique fontaine et son atmosphère paisible invitent chaleureusement à la rêverie lors de vos promenades.", false, 45.50845642654889, -73.55451817960389, 4.6),
            Recommendation(R.string.place_viane, R.drawable.categorie_parc_2, Category.PARC,
                "Explorez ce grand parc urbain au riche passé architectural. Ses installations contemporaines et sa verdure apaisante offrent un bel espace de détente à quelques pas du Vieux-Valmont.", false, 45.511781295415126, -73.55505019348945, 4.2),
            Recommendation(R.string.place_ville_neuve, R.drawable.categorie_parc_1, Category.PARC,
                "Rencontrez-vous sur cette esplanade moderne au pied de notre célèbre tour cruciforme. C'est un point de convergence élégant et dynamique, parfait pour ressentir l'énergie vibrante du centre-ville.", false, 45.501120935745185, -73.5690239461156, 4.3),
            Recommendation(R.string.galerie_commerce_valmont, R.drawable.categorie_parc_2, Category.PARC,
                "Promenez-vous sous cette immense verrière spectaculaire. Ce passage lumineux et chaleureux abrite une jolie fontaine apaisante, une véritable oasis architecturale étonnante cachée en plein cœur du quartier des affaires.", false, 45.50177113543445, -73.56081063393391, 4.5),

            // Restaurants
            Recommendation(R.string.restaurant_giacomo, R.drawable.categorie_restaurant_1, Category.RESTAURANT,
                "Dégustez d'authentiques délices italiens dans un décor rustique et chic. Cette trattoria chaleureuse du Vieux-Valmont vous séduira par ses pâtes fraîches savoureuses et son ambiance incroyablement conviviale.", false, 45.507732841241754, -73.55327233349273, 4.5),
            Recommendation(R.string.restaurant_la_glaciere, R.drawable.categorie_restaurant_1, Category.RESTAURANT,
                "Vivez l'expérience incontournable de la poutine valmontaise, de jour comme de nuit. Ce lieu coloré et vibrant déborde d'énergie et vous accueille toujours avec un grand sourire.", false, 45.525307882261934, -73.57478746361305, 4.4),
            Recommendation(R.string.restaurant_melodie, R.drawable.categorie_restaurant_1, Category.RESTAURANT,
                "Laissez-vous porter par les douces notes de jazz en direct. Ce charmant bistro français vous propose une cuisine réconfortante et généreuse dans une atmosphère feutrée très romantique.", false, 45.50546634422846, -73.55397072990506, 4.5),
            Recommendation(R.string.restaurant_pizza_il_fuoco, R.drawable.categorie_restaurant_1, Category.RESTAURANT,
                "Dégustez de succulentes pizzas au feu de bois dans ce restaurant familial bien-aimé. Ses portions généreuses et son ambiance authentique vous feront immédiatement vous sentir comme en Italie.", false, 45.503992408915245, -73.56823608392955, 4.6),
            Recommendation(R.string.restaurant_cafe_reine, R.drawable.categorie_restaurant_1, Category.RESTAURANT,
                "Offrez-vous un brunch majestueux dans un décor théâtral digne d'un boudoir. Les pâtisseries décadentes et l'accueil exceptionnel de Tante Solange vous feront passer un moment absolument merveilleux.", false, 45.54357545873372, -73.59601238170391, 4.7),
            Recommendation(R.string.restaurant_ruby_valmont, R.drawable.categorie_restaurant_1, Category.RESTAURANT,
                "Découvrez des saveurs audacieuses dans une ambiance décontractée et stylée. Cet endroit chaleureux est parfait pour partager de succulents petits plats réconfortants avec tous vos amis chers.", true, 45.46897916273016, -73.58270829491231, 4.5),
            Recommendation(R.string.restaurant_saint_vivien, R.drawable.categorie_restaurant_1, Category.RESTAURANT,
                "Succombez à l'odeur irrésistible des célèbres bagels chauds cuits au feu de bois. Une institution valmontaise authentique où chaque bouchée croustillante vous fera fondre de pur bonheur.", false, 45.52842149066278, -73.57901636762847, 4.6)
        )
    }
}
