package com.example.a3_1mod1c2.api

import com.example.a3_1mod1c2.utils.Constants
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    val api: ApiService by lazy {

        Retrofit.Builder()

            .baseUrl(Constants.BASE_URL)

            .addConverterFactory(
                GsonConverterFactory.create()
            )

            .build()

            .create(ApiService::class.java)

    }

}