package com.example.albumapp.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.albumapp.data.repository.ArtistRepository
import com.example.albumapp.ui.model.AlbumDetailModel
import com.example.albumapp.ui.model.TrackModel
import kotlinx.coroutines.launch

class AlbumDetailViewModel : ViewModel() {
    private val dataRepository = ArtistRepository()
    val albumContent = mutableStateOf<AlbumDetailModel?>(null)
    val trackList = mutableStateOf<List<TrackModel>>(emptyList())
    val loadingStatus = mutableStateOf(false)
    val errorMessage = mutableStateOf<String?>(null)

    fun fetchAlbumContent(albumIdentifier: String) {
        loadingStatus.value = true
        errorMessage.value = null
        albumContent.value = null
        trackList.value = emptyList()

        viewModelScope.launch {
            val albumDetails = dataRepository.fetchAlbumInformation(albumIdentifier)
            val tracks = dataRepository.fetchTrackListing(albumIdentifier)

            albumContent.value = albumDetails
            trackList.value = tracks

            if (albumDetails == null) {
                errorMessage.value = "Album not found"
            }
            loadingStatus.value = false
        }
    }
}