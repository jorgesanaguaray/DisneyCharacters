package com.jorgesanaguaray.disneycharacters.detail.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jorgesanaguaray.disneycharacters.detail.domain.usecase.GetCharacterByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Created by Jorge Sanaguaray
 */

@HiltViewModel
class DetailViewModel @Inject constructor(

    private val getCharacterByIdUseCase: GetCharacterByIdUseCase

) : ViewModel() {

    var detailState by mutableStateOf(DetailState())
        private set

    fun getCharacterById(id: Int) {

        viewModelScope.launch {

            detailState = detailState.copy(isLoading = true)

            getCharacterByIdUseCase(id).onSuccess {

                detailState = detailState.copy(character = it)

            }.onFailure {}

            detailState = detailState.copy(isLoading = false)

        }

    }

}