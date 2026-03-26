package com.mexiti.catphotoapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mexiti.catphotoapp.model.Artwork
import com.mexiti.catphotoapp.network.ArtApi
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface ArtUiState {
    data class Success(val artworks: List<Artwork>, val iiifUrl: String) : ArtUiState
    object Error : ArtUiState
    object Loading : ArtUiState
}

class ArtViewModel : ViewModel() {
    var artUiState: ArtUiState by mutableStateOf(ArtUiState.Loading)
        private set

    init {
        getArtworks()
    }

    private fun getArtworks() {
        viewModelScope.launch {
            artUiState = try {
                val response = ArtApi.retrofitService.getArtworks()
                ArtUiState.Success(
                    artworks = response.data,
                    iiifUrl = response.config.iiifUrl
                )
            } catch (e: IOException) {
                ArtUiState.Error
            } catch (e: Exception) {
                ArtUiState.Error
            }
        }
    }
}
