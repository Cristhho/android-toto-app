package com.juandgaines.todoapp.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.juandgaines.todoapp.presentation.detail.DetailViewModel
import com.juandgaines.todoapp.presentation.detail.TaskScreenRoot
import com.juandgaines.todoapp.presentation.home.HomeScreenRoot
import com.juandgaines.todoapp.presentation.home.HomeScreenViewModel
import kotlinx.serialization.Serializable

@Composable
fun NavigationRoot(navController: NavHostController) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        NavHost(
            navController = navController,
            startDestination = HomeDestination,
        ) {
            composable<HomeDestination> {
                val viewModel = viewModel<HomeScreenViewModel>(
                    factory = HomeScreenViewModel.Factory
                )
                HomeScreenRoot(viewModel) {
                    navController.navigate(DetailDestination(it))
                }
            }
            composable<DetailDestination> {
                val viewModel = viewModel<DetailViewModel>(
                    factory = DetailViewModel.Factory
                )
                TaskScreenRoot(viewModel) {
                    navController.navigateUp()
                }
            }
        }
    }
}

@Serializable
object HomeDestination

@Serializable
data class DetailDestination(val taskId: String? = null)
