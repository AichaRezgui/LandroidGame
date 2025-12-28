package com.example.landroidgame.data.api

import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.GET

interface ImageApi {

    @GET("400/200")
    suspend fun getRandomImage(): Response<ResponseBody>
}