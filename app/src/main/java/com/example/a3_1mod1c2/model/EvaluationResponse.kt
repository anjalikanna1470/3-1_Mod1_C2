package com.example.a3_1mod1c2.model

data class EvaluationResponse(

    val prompt: String,

    val generated_text: String,

    val accuracy: Double,

    val coherence: Double,

    val perplexity: Double,

    val overall: Double
)