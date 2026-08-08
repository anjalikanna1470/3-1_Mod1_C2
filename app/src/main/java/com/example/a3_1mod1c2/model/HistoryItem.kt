package com.example.a3_1mod1c2.model

data class HistoryItem(

    val prompt: String,

    val generatedText: String,

    val accuracy: Double,

    val coherence: Double,

    val perplexity: Double,

    val overall: Double

)