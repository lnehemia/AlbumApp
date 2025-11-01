package com.example.albumapp.data.service

import com.example.albumapp.data.dto.ResponseAlbum
import com.example.albumapp.data.dto.ResponseArtist
import com.example.albumapp.data.dto.ResponseDetailAlbum
import com.example.albumapp.data.dto.ResponseTrackAlbum
import retrofit2.http.GET
import retrofit2.http.Query

interface ArtistService {
    @GET("search.php")
    suspend fun fetchArtistData(
        @Query("s") artistQuery: String
    ): ResponseArtist

    @GET("searchalbum.php")
    suspend fun fetchAlbumList(
        @Query("s") artistQuery: String
    ): ResponseAlbum

    @GET("album.php")
    suspend fun fetchAlbumDetails(
        @Query("m") albumIdentifier: String
    ): ResponseDetailAlbum

    @GET("track.php")
    suspend fun fetchAlbumTracks(
        @Query("m") albumIdentifier: String
    ): ResponseTrackAlbum
}