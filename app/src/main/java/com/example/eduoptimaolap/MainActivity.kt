package com.example.eduoptimaolap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.eduoptimaolap.ui.theme.EduOptimaTheme
import com.example.eduoptimaolap.EduOptimaApp
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EduOptimaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    EduOptimaApp()
                }
            }
        }
    }
}

@Composable
fun EduOptimaApp() {
    val navController = rememberNavController()
    AppNavigation(navController = navController)
}

@Preview(showBackground = true)
@Composable
fun EduOptimaAppPreview() {
    EduOptimaTheme {
        EduOptimaApp()
    }
}