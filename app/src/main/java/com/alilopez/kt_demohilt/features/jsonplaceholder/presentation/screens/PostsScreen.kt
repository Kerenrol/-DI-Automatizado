package com.alilopez.kt_demohilt.features.jsonplaceholder.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.alilopez.kt_demohilt.core.navigation.AppScreens
import com.alilopez.kt_demohilt.features.jsonplaceholder.presentation.components.PostsCard
import com.alilopez.kt_demohilt.features.jsonplaceholder.presentation.viewmodels.PostsViewModel

@Composable
fun PostsScreen(
    navController: NavController,
    viewModel: PostsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        if (uiState.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else if (uiState.error != null) {
            Text(
                text = uiState.error!!,
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            Column {
                Button(onClick = { navController.navigate(AppScreens.CharactersScreen.route) }) {
                    Text("Go to Characters")
                }
                LazyColumn {
                    items(uiState.posts) { post ->
                        PostsCard(post = post)
                    }
                }
            }
        }
    }
}