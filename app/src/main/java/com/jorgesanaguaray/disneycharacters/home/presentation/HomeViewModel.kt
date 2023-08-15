package com.jorgesanaguaray.disneycharacters.home.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jorgesanaguaray.disneycharacters.home.domain.usecase.GetCharactersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Created by Jorge Sanaguaray
 */

@HiltViewModel
class HomeViewModel @Inject constructor(

    private val getCharactersUseCase: GetCharactersUseCase

) : ViewModel() {

    var homeState by mutableStateOf(HomeState())
        private set

    init {

        viewModelScope.launch {

            homeState = homeState.copy(isLoading = true)

            getCharactersUseCase().onSuccess {

                homeState = homeState.copy(characters = it)

            }.onFailure {}

            homeState = homeState.copy(isLoading = false)

        }

    }

}