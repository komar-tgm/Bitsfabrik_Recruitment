package com.example.recruitmenttest.data.remote.api.contact

import com.example.recruitmenttest.data.model.Company
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

/**
 * Service interface and class for getting Company Contact infos
 * NOTE: no instance of using is found in example
 */
interface ContactService {
    suspend fun getCompanyContactDetails(): Result<Company>
}

class ContactServiceImpl(
    private val client: HttpClient
): ContactService {
    override suspend fun getCompanyContactDetails(): Result<Company> = runCatching {
        client.get("contact").body()
    }
}