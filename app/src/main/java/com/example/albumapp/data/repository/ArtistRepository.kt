package com.example.albumapp.data.repository

import com.example.albumapp.data.container.RetrofitContainer
import com.example.albumapp.data.dto.Album
import com.example.albumapp.data.dto.Artist
import com.example.albumapp.data.dto.AlbumDetail
import com.example.albumapp.data.dto.Track
import com.example.albumapp.ui.model.AlbumDetailModel
import com.example.albumapp.ui.model.AlbumModel
import com.example.albumapp.ui.model.ArtistModel
import com.example.albumapp.ui.model.TrackModel

class ArtistRepository {
    private val apiClient = RetrofitContainer.apiService

    suspend fun fetchArtistInfo(artistQuery: String): ArtistModel? {
        val apiResponse = apiClient.fetchArtistData(artistQuery)

        return if (apiResponse.artists != null && apiResponse.artists.isNotEmpty()) {
            val artistData: Artist = apiResponse.artists[0]
            ArtistModel(
                identifier = artistData.idArtist ?: "",
                artistName = artistData.strArtist ?: "Unknown Artist",
                category = artistData.strGenre ?: "Unknown",
                bio = artistData.strBiographyEN ?: "No biography available",
                imageUrl = artistData.strArtistThumb
            )
        } else {
            null
        }
    }

    suspend fun fetchArtistAlbums(artistQuery: String): List<AlbumModel> {
        val apiResponse = apiClient.fetchAlbumList(artistQuery)

        if (apiResponse.album == null || apiResponse.album.isEmpty()) {
            return emptyList()
        }

        val albumsCollection = mutableListOf<AlbumModel>()

        for (albumData: Album in apiResponse.album) {
            if (albumData.idAlbum.isNullOrEmpty() || albumData.strAlbum.isNullOrEmpty()) {
                continue
            }

            val albumItem = AlbumModel(
                identifier = albumData.idAlbum ?: "",
                title = albumData.strAlbum,
                creator = albumData.strArtist ?: artistQuery,
                releaseYear = albumData.intYearReleased ?: "Unknown",
                category = albumData.strGenre ?: "Unknown",
                coverUrl = albumData.strAlbumThumb
            )

            albumsCollection.add(albumItem)
        }

        return albumsCollection.toList()
    }

    suspend fun fetchAlbumInformation(albumIdentifier: String): AlbumDetailModel? {
        val apiResponse = apiClient.fetchAlbumDetails(albumIdentifier)
        return if (apiResponse.album != null && apiResponse.album.isNotEmpty()) {
            val albumData: AlbumDetail = apiResponse.album[0]
            AlbumDetailModel(
                identifier = albumData.idAlbum ?: "",
                title = albumData.strAlbum ?: "Unknown Album",
                creator = albumData.strArtist ?: "Unknown Artist",
                releaseYear = albumData.intYearReleased ?: "Unknown",
                category = albumData.strGenre ?: "Unknown",
                coverUrl = albumData.strAlbumThumb,
                details = albumData.strDescriptionEN ?: "No description available"
            )
        } else {
            null
        }
    }

    suspend fun fetchTrackListing(albumIdentifier: String): List<TrackModel> {
        val apiResponse = apiClient.fetchAlbumTracks(albumIdentifier)
        return apiResponse.track?.map { trackData: Track ->
            TrackModel(
                identifier = trackData.idTrack,
                trackName = trackData.strTrack ?: "Unknown Track",
                albumTitle = trackData.strAlbum ?: "Unknown Album",
                length = trackData.intDuration ?: "0"
            )
        } ?: emptyList()
    }
}