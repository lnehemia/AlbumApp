package com.example.albumapp.ui.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.albumapp.ui.model.AlbumDetailModel
import com.example.albumapp.ui.model.TrackModel
import com.example.albumapp.ui.viewmodel.AlbumDetailViewModel

@Composable
fun AlbumDetailScreen(
    albumId: String,
    onAlbumNameLoaded: (String) -> Unit = {},
    viewModel: AlbumDetailViewModel = viewModel()
) {
    LaunchedEffect(albumId) {
        viewModel.fetchAlbumContent(albumId)
    }
    LaunchedEffect(viewModel.albumContent.value) {
        viewModel.albumContent.value?.let { albumDetail ->
            onAlbumNameLoaded(albumDetail.title)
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
                CircularProgressIndicator(color = Color(0xFFD65D0E))

            viewModel.errorMessage.value != null ->
                Text(
                    text = "Error: ${viewModel.errorMessage.value ?: ""}",
                    color = Color(0xFFE74C3C),
                    fontSize = 16.sp
                )

            viewModel.albumContent.value != null ->
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF1E1E1E))
                ) {
                    item {
                        AlbumDetailCardView(viewModel.albumContent.value!!)
                    }
                    item {
                        Text(
                            text = "Tracks",
                            color = Color(0xFFc6a73e),
                            fontSize = 20.sp,
                            modifier = Modifier.padding(horizontal = 15.dp, vertical = 10.dp)
                        )
                    }
                    itemsIndexed(viewModel.trackList.value) { index, track ->
                        TrackItemView(track = track, position = index + 1)
                    }
                    item { Spacer(modifier = Modifier.height(15.dp)) }
                }
        }
    }
}

@Composable
fun AlbumDetailCardView(albumDetail: AlbumDetailModel) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(15.dp),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, Color(0xFF3b3d3c)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1b1f20))
    ) {
        Column {
            albumDetail.coverUrl?.let { imageUrl ->
                AsyncImage(
                    model = imageUrl,
                    contentDescription = "Album Cover",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )
            }
            Column(
                modifier = Modifier.padding(15.dp)
            ) {
                Text(
                    text = albumDetail.title,
                    color = Color(0xFFbcbaaa),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "${albumDetail.releaseYear} - ${albumDetail.category}",
                    color = Color(0xFFbcbaaa),
                    fontSize = 16.sp,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                if (albumDetail.details.isNotBlank()) {
                    Text(
                        text = albumDetail.details,
                        color = Color(0xFFbcbaaa),
                        fontSize = 14.sp,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun TrackItemView(track: TrackModel, position: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1E1E1E))
            .padding(vertical = 10.dp, horizontal = 15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(Color(0xFF483b2b))
                .padding(horizontal = 15.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = position.toString(),
                color = Color(0xffaa9453),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.width(15.dp))
        Text(
            text = track.trackName,
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = formatTrackDuration(track.length),
            color = Color(0xFFBBBBBB),
            fontSize = 13.sp
        )
    }
    Box(
        modifier = Modifier
            .height(1.dp)
            .fillMaxWidth()
            .padding(horizontal = 15.dp)
            .background(Color(0xFF3b3d3c))
    )
}

private fun formatTrackDuration(duration: String): String {
    if (duration.isEmpty() || duration == "0") return "0:00"

    return try {
        var totalSeconds = duration.toLongOrNull() ?: 0

        when {
            duration.contains(":") -> duration
            totalSeconds >= 1000 -> {
                totalSeconds /= 1000
                val minutes = totalSeconds / 60
                val seconds = totalSeconds % 60
                "$minutes:${seconds.toString().padStart(2, '0')}"
            }
            else -> {
                val minutes = totalSeconds / 60
                val seconds = totalSeconds % 60
                "$minutes:${seconds.toString().padStart(2, '0')}"
            }
        }
    } catch (e: Exception) {
        "0:00"
    }
}