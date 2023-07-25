package com.jorgesanaguaray.disneycharacters

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.jorgesanaguaray.disneycharacters.detail.presentation.DetailScreen
import com.jorgesanaguaray.disneycharacters.detail.presentation.DetailViewModel
import com.jorgesanaguaray.disneycharacters.home.presentation.HomeScreen
import com.jorgesanaguaray.disneycharacters.home.presentation.HomeViewModel
import com.jorgesanaguaray.disneycharacters.ui.theme.DisneyCharactersTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val homeViewModel by viewModels<HomeViewModel>()
    private val detailViewModel by viewModels<DetailViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            DisneyCharactersTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "home") {

                        composable(
                            route = "home"
                        ) {

                            HomeScreen(homeViewModel = homeViewModel) {
                                navController.navigate("detail/$it")
                            }

                        }

                        composable(
                            route = "detail/{id}",
                            arguments = listOf(navArgument("id") { type = NavType.IntType })
                        ) {

                            val id = it.arguments?.getInt("id") ?: 0
                            DetailScreen(id = id, detailViewModel = detailViewModel)

                        }

                    }

                }

            }

        }

    }

}