package com.example.albumapp.ui.model

data class AlbumModel(
    val identifier: String,
    val title: String,
    val creator: String,
    val releaseYear: String,
    val category: String,
    val coverUrl: String?
)