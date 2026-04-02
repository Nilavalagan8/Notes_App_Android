package com.example.notes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.notes.ui.detail.DetailViewModel
import com.example.notes.ui.home.HomeViewModel
import com.example.notes.ui.navigation.NavGraph
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()
            val homeViewModel: HomeViewModel = koinViewModel()

            NavGraph(
                navController = navController,
                homeViewModel = homeViewModel
            )
        }
    }
}

