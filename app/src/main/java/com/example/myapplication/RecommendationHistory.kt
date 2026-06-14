package com.example.myapplication

import kotlinx.serialization.Serializable

@Serializable
data class RecommendationHistory(
    val user_id: String,
    val category: String,
    val detail_scent: String,
    val timing: String,
    val sub_scent: String,
    val recommended_perfumes: String
)