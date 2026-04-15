package com.example.recruitmenttest.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewModelScope
import com.example.recruitmenttest.presentation.home.HomeContract
import com.example.recruitmenttest.presentation.home.HomeViewModel
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = koinViewModel(),
    onNavigateToTourDetail: (Long) -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.handleIntent(HomeContract.Intent.LoadAllTours)
    }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when(effect) {
                is HomeContract.Effect.LogAPIResponse -> println(effect.message)
                is HomeContract.Effect.NavigateToTourDetail -> {}
            }
        }
    }

    Scaffold() {
        Column(
            modifier = Modifier.padding(it)
        ) {
            Text("Home Screen")
        }
    }
}