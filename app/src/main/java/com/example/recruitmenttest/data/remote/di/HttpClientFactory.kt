package com.example.recruitmenttest.data.remote.di

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.*
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

/**
 * set up and config of httpClient using ktor and base url
 */
val httpClient: HttpClient = HttpClient(OkHttp) {
    defaultRequest {
        url("https://bitsfabrik.com/projekte/imaginary/api/")
    }
    install(ContentNegotiation) {
        json(Json {
            ignoreUnknownKeys = true
            isLenient = true
        })
    }
    install(Logging) { level = LogLevel.INFO }
}