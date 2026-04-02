package com.example.notes.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.notes.ui.detail.DetailScreen
import com.example.notes.ui.detail.DetailViewModel
import com.example.notes.ui.home.HomeScreen
import com.example.notes.ui.home.HomeViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    homeViewModel: HomeViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                onNoteClick = { id -> navController.navigate(Routes.detail(id)) },
                onAddClick = { navController.navigate(Routes.DETAIL) },
                viewModel = homeViewModel
            )
        }

        composable(Routes.DETAIL) {
            val detailViewModel: DetailViewModel = koinViewModel()
            DetailScreen(
                noteId = null,
                onBack = { navController.popBackStack() },
                viewModel = detailViewModel
            )
        }

        composable(Routes.DETAIL_WITH_ID) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            val detailViewModel: DetailViewModel = koinViewModel()
            DetailScreen(
                noteId = id,
                onBack = { navController.popBackStack() },
                viewModel = detailViewModel
            )
        }
    }
}