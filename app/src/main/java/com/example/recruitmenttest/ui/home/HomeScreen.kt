package com.example.recruitmenttest.ui.home

import android.content.res.Configuration
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.recruitmenttest.R
import com.example.recruitmenttest.presentation.home.HomeContract
import com.example.recruitmenttest.presentation.home.HomeViewModel
import com.example.recruitmenttest.ui.detail.composables.LandscapeTourDetailView
import com.example.recruitmenttest.ui.home.composables.HomeContent
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = koinViewModel(),
    onNavigateToTourDetail: (Long) -> Unit
) {
    val TAG = "HOMESCREEN"

    val state = viewModel.state.collectAsState()
    val orientation = LocalConfiguration.current.orientation

    // on launch/composition -> request tours from viewmodel, depending on with list is selected
    LaunchedEffect(Unit) {
        viewModel.handleIntent(HomeContract.Intent.LoadTours(listType = state.value.currentList))
    }

    // collecting and handling effects
    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when(effect) {
                is HomeContract.Effect.LogAPIResponse -> Log.i(TAG, effect.message)
                is HomeContract.Effect.NavigateToTourDetail -> {
                    if (orientation == Configuration.ORIENTATION_PORTRAIT) {
                        onNavigateToTourDetail(effect.tourID)
                    }
                }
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
                        onClick = {
                            // does nothing as per example
                        }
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
        // lift HomeContent out of statements and store for both cases -> reduce boilerplate
        val homeContent: @Composable (Modifier) -> Unit = { modifier ->
            HomeContent(
                modifier = modifier,
                tours = state.value.tours,
                onAllClicked = {
                    viewModel.handleIntent(HomeContract.Intent.LoadTours(HomeContract.ListType.ALL))
                },
                onTop5Clicked = {
                    viewModel.handleIntent(HomeContract.Intent.LoadTours(HomeContract.ListType.TOP5))
                },
                onTourClicked = { tourID ->
                    viewModel.handleIntent(HomeContract.Intent.OnTourClicked(tourID))
                }
            )
        }

        // handling the Orientation here
        when (orientation) {
            Configuration.ORIENTATION_PORTRAIT -> {
                homeContent(Modifier.padding(it))
            }
            Configuration.ORIENTATION_LANDSCAPE -> {
                Row(
                    modifier = Modifier.fillMaxSize()
                ) {
                    homeContent(Modifier.padding(it).fillMaxWidth(.5f))

                    LandscapeTourDetailView(
                        selectedTourId = state.value.selectedTourID,
                        modifier = Modifier.padding(it).fillMaxSize()
                    )
                }
            }
        }
    }
}
