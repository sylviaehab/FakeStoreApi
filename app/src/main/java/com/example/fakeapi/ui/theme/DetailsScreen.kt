package com.example.fakeapi.ui.theme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.fakeapi.SplashScreen
import com.example.fakeapi.model.Product

@Composable
fun DetailScreen(product: Product) {
    Column(modifier = Modifier.padding(16.dp)) {
        AsyncImage(
            model = product.images.firstOrNull(),
            contentDescription = "Details For The Screen",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(product.title, color = Color.Red)
        Text("Price: $${product.price}")
        Text(product.description)
    }
}

