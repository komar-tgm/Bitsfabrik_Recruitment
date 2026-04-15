package com.example.recruitmenttest.data.remote.api.tour

import com.example.recruitmenttest.data.model.Tour
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

/**
 * Service interface and class for Tours
 */
interface TourService {
    suspend fun getAllTours(): Result<List<Tour>>
    suspend fun getTop5Tours(): Result<List<Tour>>
    suspend fun getTourByID(id: Long): Result<Tour>
}
class TourServiceImpl(
    private val client: HttpClient
): TourService {
    override suspend fun getAllTours(): Result<List<Tour>> = runCatching {
        client.get("tours").body()
    }

    override suspend fun getTop5Tours(): Result<List<Tour>> = runCatching {
        client.get("tours/top5").body()
    }

    override suspend fun getTourByID(id: Long): Result<Tour> = runCatching {
        client.get("tours/${id}").body()
    }

}