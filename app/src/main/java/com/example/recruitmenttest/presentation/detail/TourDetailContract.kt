package com.example.recruitmenttest.presentation.detail

import com.example.recruitmenttest.data.model.Tour

/**
 * Definition of Contract for Tour details
 */
object TourDetailContract {
    data class State(
        val isLoading: Boolean = false,
        val tour: Tour = Tour()
    )

    sealed class Intent {
        data class LoadTour(val tourID: Long): Intent()
        object NavigateBack: Intent()
        object OnBookClicked: Intent()
    }

    sealed class Effect {
        object NavigateBack: Effect()
        data class LogAPIResponse(val message: String): Effect()
    }
}