package com.example.albumapp.ui.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.albumapp.ui.view.AlbumDetailScreen
import com.example.albumapp.ui.view.ArtistScreen

enum class AppScreen(
    val screenTitle: String
) {
    Artist("Artist Explorer"),
    AlbumDetail("Album Detail")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route

    var currentArtistName by remember { mutableStateOf("") }
    var currentAlbumTitle by remember { mutableStateOf("Album Detail") }

    Scaffold(
        topBar = {
            when {
                currentRoute?.startsWith(AppScreen.AlbumDetail.name) == true ->
                    CustomAppBar(
                        title = currentAlbumTitle,
                        navigationController = navController
                    )
                else ->
                    CustomAppBar(
                        title = if (currentArtistName.isNotEmpty()) currentArtistName else "Loading...",
                        navigationController = navController
                    )
            }
        }
    ) { innerPadding ->
        NavHost(
            modifier = Modifier.padding(innerPadding),
            navController = navController,
            startDestination = "${AppScreen.Artist.name}/Charlie Puth"
        ) {
            composable("${AppScreen.Artist.name}/{artistName}") { backStackEntry ->
                val artistName = backStackEntry.arguments?.getString("artistName") ?: "Charlie Puth"

                LaunchedEffect(artistName) {
                    currentArtistName = artistName
                }

                ArtistScreen(
                    artistName = artistName,
                    onAlbumSelected = { album ->
                        currentAlbumTitle = album.title
                        navController.navigate("${AppScreen.AlbumDetail.name}/${album.identifier}")
                    },
                    onArtistNameLoaded = { loadedArtistName ->
                        currentArtistName = loadedArtistName
                    }
                )
            }
            composable("${AppScreen.AlbumDetail.name}/{albumId}") { backStackEntry ->
                val albumId = backStackEntry.arguments?.getString("albumId") ?: ""
                AlbumDetailScreen(
                    albumId = albumId,
                    onAlbumNameLoaded = { albumName ->
                        currentAlbumTitle = albumName
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomAppBar(
    title: String,
    navigationController: NavHostController
) {
    val currentBackStack by navigationController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route
    val showBackNavigation = currentRoute?.startsWith(AppScreen.AlbumDetail.name) == true

    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1b1f20)),
        title = {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    if (showBackNavigation) {
                        IconButton(onClick = { navigationController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    } else {
                        Box(modifier = Modifier.width(48.dp))
                    }
                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = title,
                            color = Color(0xFFbebdb4),
                            fontSize = 22.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Box(modifier = Modifier.width(48.dp))
                }
            }
        },
        navigationIcon = {}
    )
}