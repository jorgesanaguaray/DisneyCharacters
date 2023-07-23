package com.jorgesanaguaray.disneycharacters

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.jorgesanaguaray.disneycharacters.home.presentation.HomeScreen
import com.jorgesanaguaray.disneycharacters.home.presentation.HomeViewModel
import com.jorgesanaguaray.disneycharacters.ui.theme.DisneyCharactersTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val homeViewModel by viewModels<HomeViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            DisneyCharactersTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    HomeScreen(homeViewModel = homeViewModel) {
                        Toast.makeText(this, "$it", Toast.LENGTH_SHORT).show()
                    }

                }

            }

        }

    }

}