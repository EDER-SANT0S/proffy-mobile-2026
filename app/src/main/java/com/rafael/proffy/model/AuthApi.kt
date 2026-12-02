package com.rafael.proffy.model

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface AuthApi {
    @POST("/sessions")
    fun login(@Header("x-platform")platform: String,
              @Body request: LoginRequest
    ): Call<LoginResponse>
}