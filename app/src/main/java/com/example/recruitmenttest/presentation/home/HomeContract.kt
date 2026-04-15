package com.example.recruitmenttest.presentation.home

import com.example.recruitmenttest.data.model.Tour

object HomeContract {
    data class State(
        val isLoading: Boolean = false,
        val tours: List<Tour> = emptyList()
    )

    sealed class Intent {
        object LoadAllTours: Intent()
        object LoadTop5Tours: Intent()
        data class NavigateToTourDetail(val tourID: Long): Intent()
    }

    sealed class Effect {
        data class NavigateToTourDetail(val tourID: Long): Effect()
        data class LogAPIResponse(val message: String): Effect()
    }
}