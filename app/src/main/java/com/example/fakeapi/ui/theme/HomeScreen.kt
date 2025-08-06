package com.example.fakeapi.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberImagePainter
import com.example.fakeapi.model.Product
import com.example.fakeapi.viewModel.Result

import com.example.fakeapi.Navigation
import com.example.fakeapi.viewModel.ProductViewModel

@Composable
fun HomeScreen(viewModel: ProductViewModel, navController: NavController) {
    val state = viewModel.products.collectAsState()

    when (val result = state.value) {
        is Result.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                CircularProgressIndicator ()
            }
        }

        is Result.Error -> {
            Snackbar { Text(result.message) }
        }

        is Result.Success -> {
            LazyColumn {
                items(result.data) { product ->
                    ProductItem(product = product) {
                        navController.navigate("detail/${product.id}")
                    }
                }
            }
        }
    }
}

@Composable
fun ProductItem(product: Product, onClick: () -> Unit) {
    Card (
        modifier = Modifier
            .padding(9.dp)
            .fillMaxWidth()
            .clickable { onClick() },

    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            Image(
                painter = rememberImagePainter(product.images.firstOrNull()),
                contentDescription = null,
                modifier = Modifier.size(64.dp).clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(text = product.title, style = MaterialTheme .typography.titleMedium)
                Text(text = "$${product.price}", style = MaterialTheme .typography.bodySmall)
            }
        }
    }
}
