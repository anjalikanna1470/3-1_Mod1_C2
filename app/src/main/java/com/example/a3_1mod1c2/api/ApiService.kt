package com.example.a3_1mod1c2.api

import com.example.a3_1mod1c2.model.EvaluationResponse
import com.example.a3_1mod1c2.model.PromptRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("generate")
    suspend fun generateText(

        @Body request: PromptRequest

    ): Response<EvaluationResponse>

}