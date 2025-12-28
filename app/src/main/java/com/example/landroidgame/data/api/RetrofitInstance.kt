package com.example.landroidgame.data.api

import retrofit2.Retrofit

object RetrofitInstance {

    val api: ImageApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://picsum.photos/")
            .build()
            .create(ImageApi::class.java)
    }
}