package com.example.a3_1mod1c2.repository

import com.example.a3_1mod1c2.api.RetrofitClient
import com.example.a3_1mod1c2.model.EvaluationResponse
import com.example.a3_1mod1c2.model.PromptRequest
import retrofit2.Response

class EvaluationRepository {

    suspend fun generate(

        prompt:String

    ):Response<EvaluationResponse>{

        return RetrofitClient.api.generateText(

            PromptRequest(prompt)

        )

    }

}