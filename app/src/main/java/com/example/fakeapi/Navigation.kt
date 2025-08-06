package com.example.fakeapi
import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.fakeapi.ui.HomeScreen
import com.example.fakeapi.model.Product
import com.example.fakeapi.viewModel.ProductViewModel
import com.example.fakeapi.ui.theme.DetailScreen
import com.example.fakeapi.viewModel.Result


@SuppressLint("StateFlowValueCalledInComposition")
@Composable
fun Navigation(viewModel: ProductViewModel) {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "home") {
        composable("home") {
            HomeScreen(viewModel = viewModel, navController = navController)
        }

        composable(
            route = "detail/{productId}",
            arguments = listOf(navArgument("productId") {
                type = NavType.IntType
            })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId")
            val productList = (viewModel.products.value as? Result.Success)?.data
            val product = productList?.find { it.id == productId }

            product?.let {
                DetailScreen(product = it)
            }
        }
    }
}

