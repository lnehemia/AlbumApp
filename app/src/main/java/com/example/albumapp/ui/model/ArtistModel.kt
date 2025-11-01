package com.example.albumapp.ui.model

data class ArtistModel(
    val identifier: String,
    val artistName: String,
    val category: String,
    val bio: String,
    val imageUrl: String?
)