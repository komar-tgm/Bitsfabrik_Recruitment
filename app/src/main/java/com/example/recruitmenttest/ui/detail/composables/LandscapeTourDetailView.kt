package com.example.recruitmenttest.ui.detail.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.recruitmenttest.R
import com.example.recruitmenttest.presentation.detail.TourDetailContract
import com.example.recruitmenttest.presentation.detail.TourDetailViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LandscapeTourDetailView(
    selectedTourId: Long?,
    modifier: Modifier = Modifier,
    viewModel: TourDetailViewModel = koinViewModel()
) {
    LaunchedEffect(selectedTourId) {
        if (selectedTourId != null) {
            viewModel.handleIntent(TourDetailContract.Intent.LoadTour(selectedTourId))
        }
    }

    val state = viewModel.state.collectAsState()

    Box(modifier = modifier.fillMaxSize()) {
        if (selectedTourId == null) {
            Image(
                painter = painterResource(R.drawable.imaginary_logo),
                contentDescription = "Default img",
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            TourDetailContent(
                state = state.value,
                onBookClicked = {
                    viewModel.handleIntent(TourDetailContract.Intent.OnBookClicked)
                }
            )
        }
    }
}