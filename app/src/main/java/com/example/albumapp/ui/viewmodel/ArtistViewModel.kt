package com.example.albumapp.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.albumapp.data.repository.ArtistRepository
import com.example.albumapp.ui.model.AlbumModel
import com.example.albumapp.ui.model.ArtistModel
import kotlinx.coroutines.launch

class ArtistViewModel : ViewModel() {
    private val dataRepository = ArtistRepository()

    val artistData = mutableStateOf<ArtistModel?>(null)
    val albumsData = mutableStateOf<List<AlbumModel>>(emptyList())
    val loadingStatus = mutableStateOf(false)
    val errorMessage = mutableStateOf<String?>(null)

    fun loadArtistInformation(artistQuery: String) {
        loadingStatus.value = true
        errorMessage.value = null
        artistData.value = null
        albumsData.value = emptyList()

        viewModelScope.launch {
            val artistInfo = dataRepository.fetchArtistInfo(artistQuery)
            val albumsList = dataRepository.fetchArtistAlbums(artistQuery)

            artistData.value = artistInfo
            albumsData.value = albumsList

            when {
                artistInfo == null && albumsList.isEmpty() ->
                    errorMessage.value = "No artist or albums found"
                albumsList.isEmpty() ->
                    errorMessage.value = "No albums found"
            }
            loadingStatus.value = false
        }
    }
}