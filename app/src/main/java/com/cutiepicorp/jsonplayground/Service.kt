package com.cutiepicorp.jsonplayground

import retrofit2.http.GET

interface Service {
    @GET("posts/1")
    suspend fun getResponse() : JsonResponse
}