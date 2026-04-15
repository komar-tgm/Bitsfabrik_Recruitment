package com.example.recruitmenttest.presentation.detail

import androidx.lifecycle.viewModelScope
import com.example.recruitmenttest.domain.repository.tour.TourRepository
import com.example.recruitmenttest.presentation.base.BaseViewModel
import kotlinx.coroutines.launch

/**
 * concrete viewmodel implementation for Tour details
 */
class TourDetailViewModel(
    private val tourRepository: TourRepository
): BaseViewModel<TourDetailContract.State, TourDetailContract.Intent, TourDetailContract.Effect>(
    TourDetailContract.State()
) {
    override fun handleIntent(intent: TourDetailContract.Intent) {
        when(intent) {
            is TourDetailContract.Intent.LoadTour -> loadTourByID(intent.tourID)
            TourDetailContract.Intent.NavigateBack -> navigateBack()
            TourDetailContract.Intent.OnBookClicked -> onBookClicked()
        }
    }

    private fun loadTourByID(tourID: Long) {
        setState { copy(isLoading = true) }
        viewModelScope.launch {
            tourRepository.getTourByID(tourID)
                .onSuccess { tour ->
                    setState { copy(isLoading = false, tour = tour) }
                    sendEffect(TourDetailContract.Effect.LogAPIResponse("Loading single tour data successfully $tour"))
                }
                .onFailure { err ->
                    val msg = err.message ?: "Unknown error"
                    setState { copy(isLoading = false) }
                    sendEffect(TourDetailContract.Effect.LogAPIResponse(msg))
                }
        }
    }

    private fun navigateBack() {
        sendEffect(TourDetailContract.Effect.NavigateBack)
    }

    private fun onBookClicked() {
        // does nothing as of example
    }
}