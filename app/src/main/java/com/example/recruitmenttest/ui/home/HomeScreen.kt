package com.example.recruitmenttest.ui.home

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.recruitmenttest.R
import com.example.recruitmenttest.presentation.home.HomeContract
import com.example.recruitmenttest.presentation.home.HomeViewModel
import com.example.recruitmenttest.ui.home.composables.TourListItem
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = koinViewModel(),
    onNavigateToTourDetail: (Long) -> Unit
) {
    val TAG = "HOMESCREEN"

    val state = viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.handleIntent(HomeContract.Intent.LoadAllTours)
    }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when(effect) {
                is HomeContract.Effect.LogAPIResponse -> Log.i(TAG, effect.message)
                is HomeContract.Effect.NavigateToTourDetail -> onNavigateToTourDetail(effect.tourID)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.app_name))
                },
                navigationIcon = {

                    Image(
                        painterResource(R.drawable.imaginary_logo),
                        contentDescription = "APP LOGO",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(48.dp)
                    )
                },
                actions = {
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "More"
                        )
                    }

                }
            )
        }
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
            contentPadding = PaddingValues(vertical = 8.dp, horizontal = 4.dp)
        ) {
            stickyHeader {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.background       )
                ) {
                    TextButton(
                        onClick = {
                            viewModel.handleIntent(HomeContract.Intent.LoadAllTours)
                        }
                    ) {
                        Text(stringResource(R.string.btn_all))
                    }

                    TextButton(
                        onClick = {
                            viewModel.handleIntent(HomeContract.Intent.LoadTop5Tours)
                        }
                    ) {
                        Text(stringResource(R.string.btn_top5))
                    }
                }
            }
            items(state.value.tours) { tour ->
                TourListItem(tour) { tourID ->
                    viewModel.handleIntent(HomeContract.Intent.NavigateToTourDetail(tourID))
                }
            }
        }
    }
}
