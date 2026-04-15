package com.example.recruitmenttest.presentation.home

import com.example.recruitmenttest.data.model.Tour

/**
 * Definition of Contract for home screen
 */
object HomeContract {
    enum class ListType {
        ALL,
        TOP5
    }

    data class State(
        val isLoading: Boolean = false,
        val tours: List<Tour> = emptyList(),
        val currentList: ListType = ListType.ALL,
        val selectedTourID: Long? = null
    )

    sealed class Intent {
        data class LoadTours(val listType: ListType): Intent()
        data class OnTourClicked(val tourID: Long): Intent()
    }

    sealed class Effect {
        data class NavigateToTourDetail(val tourID: Long): Effect()
        data class LogAPIResponse(val message: String): Effect()
    }
}