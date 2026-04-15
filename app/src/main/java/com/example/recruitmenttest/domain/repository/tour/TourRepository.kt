package com.example.recruitmenttest.domain.repository.tour

import com.example.recruitmenttest.data.model.Tour
import com.example.recruitmenttest.data.remote.api.tour.TourService

/**
 * repository interface and class for tours
 */
interface TourRepository {
    suspend fun getAllTours(): Result<List<Tour>>
    suspend fun getTop5Tours(): Result<List<Tour>>
    suspend fun getTourByID(id: Long): Result<Tour>
}

class TourRepositoryImpl(
    private val tourService: TourService
): TourRepository {
    override suspend fun getAllTours(): Result<List<Tour>> =
        tourService.getAllTours()

    override suspend fun getTop5Tours(): Result<List<Tour>> =
        tourService.getTop5Tours()

    override suspend fun getTourByID(id: Long): Result<Tour> =
        tourService.getTourByID(id)
}