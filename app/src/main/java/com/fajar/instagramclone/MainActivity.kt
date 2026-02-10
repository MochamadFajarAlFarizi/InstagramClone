package com.fajar.instagramclone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.*
import com.fajar.instagramclone.di.DaggerAppComponent
import com.fajar.instagramclone.di.NetworkModule
import com.fajar.instagramclone.ui.screen.*
import com.fajar.instagramclone.ui.viewmodel.MainViewModel
import javax.inject.Inject

class MainActivity : ComponentActivity() {

    @Inject lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        DaggerAppComponent.builder()
            .networkModule(NetworkModule())
            .build()
            .inject(this)

        setContent {
            val navController = rememberNavController()
            val posts by viewModel.posts.collectAsState()

            Scaffold(
                bottomBar = {
                    NavigationBar(containerColor = Color.White) {
                        val navBackStackEntry by navController.currentBackStackEntryAsState()
                        val currentRoute = navBackStackEntry?.destination?.route

                        val items = listOf("home", "search", "add", "reels", "profile")

                        items.forEach { item ->
                            val isSelected = if (item == "search") currentRoute == "feed" else currentRoute == item

                            NavigationBarItem(
                                selected = isSelected,
                                onClick = {
                                    val destination = if (item == "search") "feed" else item

                                    if (destination == "home" || destination == "feed" || destination == "profile") {
                                        navController.navigate(destination) {
                                            popUpTo(navController.graph.startDestinationId) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = when(item) {
                                            "home" -> Icons.Default.Home
                                            "search" -> Icons.Default.Search
                                            "add" -> Icons.Default.AddCircle
                                            "reels" -> Icons.Default.PlayArrow
                                            else -> Icons.Default.Person
                                        },
                                        contentDescription = null,
                                        tint = if (isSelected) Color.Black else Color.Gray
                                    )
                                }
                            )
                        }
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = Modifier.padding(innerPadding)
                ) {
                    composable("home") { HomeScreen(posts) }
                    composable("feed") { FeedScreen(posts) }
                    composable("profile") { ProfileScreen() }
                }
            }
        }
    }
}