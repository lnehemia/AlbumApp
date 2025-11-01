package com.example.albumapp.ui.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.albumapp.ui.model.AlbumModel
import com.example.albumapp.ui.model.ArtistModel
import com.example.albumapp.ui.viewmodel.ArtistViewModel

@Composable
fun ArtistScreen(
    artistName: String,
    onAlbumSelected: (AlbumModel) -> Unit,
    onArtistNameLoaded: (String) -> Unit = {},
    viewModel: ArtistViewModel = viewModel()
) {
    LaunchedEffect(artistName) {
        viewModel.loadArtistInformation(artistName)
    }

    LaunchedEffect(viewModel.artistData.value) {
        viewModel.artistData.value?.let { artist ->
            onArtistNameLoaded(artist.artistName)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF272727)),
        contentAlignment = Alignment.Center
    ) {
        when {
            viewModel.loadingStatus.value ->
                CircularProgressIndicator(color = Color(0xFFf6cc50))

            viewModel.errorMessage.value != null ->
                Text(
                    text = "Error: ${viewModel.errorMessage.value ?: ""}",
                    color = Color(0xFFE74C3C),
                    fontSize = 16.sp
                )

            viewModel.artistData.value != null -> {
                val artistInfo = viewModel.artistData.value
                val albumsCollection = viewModel.albumsData.value

                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    artistInfo?.let {
                        ArtistHeaderView(artist = it)
                    }
                    AlbumGridView(
                        albums = albumsCollection,
                        onAlbumClick = onAlbumSelected
                    )
                }
            }
        }
    }
}

@Composable
fun ArtistHeaderView(artist: ArtistModel) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(380.dp)
            .padding(start = 15.dp, end = 15.dp, top = 15.dp, bottom = 0.dp)
    ) {
        AsyncImage(
            model = artist.imageUrl,
            contentDescription = "Artist",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(15.dp))
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(bottom = 40.dp, start = 15.dp)
        ) {
            Text(
                text = artist.artistName,
                color = Color.Black,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(bottom = 15.dp, start = 15.dp)
        ) {
            Text(
                text = artist.category,
                color = Color.Black,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun AlbumGridView(
    albums: List<AlbumModel>,
    onAlbumClick: (AlbumModel) -> Unit
) {
    if (albums.isNotEmpty()) {
        Column {
            Text(
                text = "Albums",
                color = Color(0xFFcfceb8),
                fontSize = 16.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 20.dp, horizontal = 15.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 15.dp),
                verticalArrangement = Arrangement.spacedBy(15.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(albums) { album ->
                    AlbumCardView(
                        album = album,
                        onClick = { onAlbumClick(album) }
                    )
                }
            }
        }
    } else {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "No albums found",
                color = Color(0xFFcfceb8)
            )
        }
    }
}

@Composable
fun AlbumCardView(album: AlbumModel, onClick: () -> Unit) {
    Card(
        border = BorderStroke(1.dp, Color(0xFF3b3d3c)),
        modifier = Modifier
            .width(160.dp)
            .clickable { onClick() }
            .clip(RoundedCornerShape(10.dp))
    ) {
        Column(
            modifier = Modifier.background(Color(0xFF1b1f20))
        ) {
            AsyncImage(
                model = album.coverUrl,
                contentDescription = album.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(10))
            )
            Column(
                modifier = Modifier.padding(10.dp)
            ) {
                Text(
                    text = album.title,
                    color = Color(0xffcac9b4),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = album.releaseYear,
                    color = Color(0xffcac9b4),
                    fontSize = 12.sp
                )
            }
        }
    }
}