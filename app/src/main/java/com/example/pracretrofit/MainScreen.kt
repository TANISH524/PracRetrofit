package com.example.pracretrofit

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MainScreen(viewModel: MainViewModel = viewModel()) {

    // ─── Data lo ViewModel se ───────────
    val users by viewModel.users.collectAsState()
    val isLoadingUsers by viewModel.isLoadingUsers.collectAsState()

    val photos by viewModel.photos.collectAsState()
    val isLoadingPhotos by viewModel.isLoadingPhotos.collectAsState()

    // ─── Screen ─────────────────────────
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // ═══ USERS SECTION ═══════════════
        Text(
            text = "👥 Users",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        when {
            isLoadingUsers -> {
                CircularProgressIndicator()
            }
            else -> {
                LazyColumn(
                    modifier = Modifier.height(300.dp)
                ) {
                    items(users) { user ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = " ${user.name}",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = " ${user.email}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Text(
                                    text = " ${user.phone}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ═══ PHOTOS SECTION ══════════════
        Text(
            text = "🖼️ Photos",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        when {
            isLoadingPhotos -> {
                CircularProgressIndicator()
            }
            else -> {
                LazyColumn(
                    modifier = Modifier.height(300.dp) 
                ) {
                    items(photos) { photo ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = " ${photo.title}",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = photo.url,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}