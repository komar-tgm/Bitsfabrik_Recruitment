package com.example.recruitmenttest.ui.detail

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import com.example.recruitmenttest.presentation.detail.TourDetailContract
import com.example.recruitmenttest.presentation.detail.TourDetailViewModel
import com.example.recruitmenttest.ui.detail.composables.TourDetailContent
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TourDetailScreen(
    viewModel: TourDetailViewModel = koinViewModel(),
    tourID: Long,
    onNavigateBack: () -> Unit,
) {
    val TAG = "TOURDETAILSCREEN"
    val state = viewModel.state.collectAsState()

    // load tour details on launch/recomposition
    LaunchedEffect(Unit) {
        viewModel.handleIntent(TourDetailContract.Intent.LoadTour(tourID))
    }

    // collecting and handling effects
    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when(effect) {
                is TourDetailContract.Effect.LogAPIResponse -> Log.i(TAG, effect.message)
                TourDetailContract.Effect.NavigateBack -> onNavigateBack()
            }
        }
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(state.value.tour.title)
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onNavigateBack()
                        }
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "ICON BACK"
                        )
                    }
                }
            )
        }
    ) {
        Column(
            modifier = Modifier.padding(it)
        ) {
            TourDetailContent(
                state = state.value
            ) {
                viewModel.handleIntent(TourDetailContract.Intent.OnBookClicked)
            }
        }
    }
}