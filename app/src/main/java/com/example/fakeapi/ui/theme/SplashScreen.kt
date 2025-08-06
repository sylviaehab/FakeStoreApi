package com.example.fakeapi

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.delay
import androidx.compose.material3.*
import androidx.core.content.ContextCompat.startActivity
import com.example.fakeapi.ui.theme.FakeApiTheme
import android.os.Bundle
import android.content.Intent

class SplashScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FakeApiTheme {
                SplashScreen {
                    startActivity(Intent(this@SplashScreen, MainActivity::class.java))
                    finish()

                }
            }
        }
    }
}


private fun SplashScreen.startActivity(context: Any) {}

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(3000)
        onTimeout()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.img), // <- Replace with your image
                contentDescription = "App Logo",
                modifier = Modifier
                    .size(180.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text("Welcome to FakeStore", style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SplashScreenPreview() {
    FakeApiTheme {
        SplashScreen(onTimeout = {})
    }
}
