package com.mauroolivo.androidelements

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Composable
internal fun InvestNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = InvestRoutes.Home) {
        composable<InvestRoutes.Home> {
            InvestScreen(
                onGetStarted = { navController.navigate(InvestRoutes.GetStarted) },
                onPopularFirst = { navController.navigate(InvestRoutes.PopularFirst) },
                onAssetSelected = { assetName ->
                    navController.navigate(InvestRoutes.AssetDetail(assetName))
                }
            )
        }
        composable<InvestRoutes.GetStarted> {
            InvestDestinationScreen(
                title = "Get started",
                onUp = { navController.navigateUp() }
            )
        }
        composable<InvestRoutes.PopularFirst> {
            InvestDestinationScreen(
                title = "Popular first investments",
                onUp = { navController.navigateUp() }
            )
        }
        composable<InvestRoutes.AssetDetail> { entry ->
            val route = entry.toRoute<InvestRoutes.AssetDetail>()
            InvestDestinationScreen(
                title = route.assetName,
                onUp = { navController.navigateUp() }
            )
        }
    }
}

private object InvestRoutes {
    @Serializable
    data object Home

    @Serializable
    data object GetStarted

    @Serializable
    data object PopularFirst

    @Serializable
    data class AssetDetail(val assetName: String)
}
