package com.example.recruitmenttest.presentation.home

import androidx.lifecycle.viewModelScope
import com.example.recruitmenttest.domain.repository.tour.TourRepository
import com.example.recruitmenttest.presentation.base.BaseViewModel
import kotlinx.coroutines.launch

class HomeViewModel(
    private val tourRepository: TourRepository
): BaseViewModel<HomeContract.State, HomeContract.Intent, HomeContract.Effect>(
    HomeContract.State()
) {
    override fun handleIntent(intent: HomeContract.Intent) {
        when(intent) {
            HomeContract.Intent.LoadAllTours -> loadAllTours()
            HomeContract.Intent.LoadTop5Tours -> loadTop5Tours()
            is HomeContract.Intent.NavigateToTourDetail -> navigateToTourDetail(intent.tourID)
        }
    }

    private fun loadAllTours() {
        setState { copy(isLoading = true) }
        viewModelScope.launch {
            tourRepository.getAllTours()
                .onSuccess { tours ->
                    setState { copy(isLoading = false, tours = tours) }
                    sendEffect(HomeContract.Effect.LogAPIResponse("Loading data successfully $tours"))
                }
                .onFailure { err ->
                    val msg = err.message ?: "Unknown error"
                    setState { copy(isLoading = false) }
                    sendEffect(HomeContract.Effect.LogAPIResponse(msg))
                }
        }
    }

    private fun loadTop5Tours() {
        setState { copy(isLoading = true) }
        viewModelScope.launch {
            tourRepository.getTop5Tours()
                .onSuccess { tours ->
                    setState { copy(isLoading = false, tours = tours) }
                    sendEffect(HomeContract.Effect.LogAPIResponse("Loading top5 data successfully $tours"))
                }
                .onFailure { err ->
                    val msg = err.message ?: "Unknown error"
                    setState { copy(isLoading = false) }
                    sendEffect(HomeContract.Effect.LogAPIResponse(msg))
                }
        }
    }

    private fun navigateToTourDetail(tourID: Long) {
        sendEffect(HomeContract.Effect.NavigateToTourDetail(tourID))
    }
}