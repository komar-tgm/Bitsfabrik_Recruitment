package com.example.recruitmenttest.domain.repository.contact

import com.example.recruitmenttest.data.model.Company
import com.example.recruitmenttest.data.remote.api.contact.ContactService

/**
 * repository interface and class for company contact details
 */
interface ContactRepository {
    suspend fun getCompanyContactDetails(): Result<Company>
}

class ContactRepositoryImpl(
    private val contactService: ContactService
): ContactRepository {
    override suspend fun getCompanyContactDetails(): Result<Company> =
        contactService.getCompanyContactDetails()

}