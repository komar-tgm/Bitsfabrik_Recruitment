package com.example.recruitmenttest.presentation.home

import androidx.lifecycle.viewModelScope
import com.example.recruitmenttest.domain.repository.tour.TourRepository
import com.example.recruitmenttest.presentation.base.BaseViewModel
import kotlinx.coroutines.launch

/**
 * concrete viewmodel implementation for home
 */
class HomeViewModel(
    private val tourRepository: TourRepository
): BaseViewModel<HomeContract.State, HomeContract.Intent, HomeContract.Effect>(
    HomeContract.State()
) {
    override fun handleIntent(intent: HomeContract.Intent) {
        when(intent) {
            is HomeContract.Intent.LoadTours -> loadTours(intent.listType)
            is HomeContract.Intent.OnTourClicked -> handleTourClicked(intent.tourID)
        }
    }

    private fun handleTourClicked(tourID: Long) {
        setState { copy(selectedTourID = tourID) }
        navigateToTourDetail(tourID)
    }

    private fun loadTours(listType: HomeContract.ListType) {
        when(listType) {
            HomeContract.ListType.ALL -> loadAllTours()
            HomeContract.ListType.TOP5 -> loadTop5Tours()
        }
    }

    private fun loadAllTours() {
        setState { copy(isLoading = true, currentList = HomeContract.ListType.ALL, selectedTourID = null) }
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
        setState { copy(isLoading = true, currentList = HomeContract.ListType.TOP5, selectedTourID = null) }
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