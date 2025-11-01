package com.example.albumapp.ui.model

data class AlbumDetailModel(
    val identifier: String,
    val title: String,
    val creator: String,
    val releaseYear: String,
    val category: String,
    val coverUrl: String?,
    val details: String
)