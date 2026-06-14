package com.example.myapplication

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import android.widget.LinearLayout
import android.widget.ImageView
import android.widget.Toast
import io.github.jan.supabase.auth.auth


@Serializable
data class RecommendedPerfumeResponse(
    val perfume_id: Long,
    val perfume_name: String,
    val brand: String,
    val top_note: String? = null,
    val middle_note: String? = null,
    val base_note: String? = null,
    val mood: String? = null
)

class ResultActivity : AppCompatActivity() {

    private var selectedCategory: String = ""
    private var selectedDetailScent: String = ""
    private var selectedTiming: String = ""
    private var selectedSubScent: String = ""
    private var selectedColor: String = "#6750A4"

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_result)

        val profileButton =

            findViewById<ImageView>(

                R.id.profileButton

            )

        profileButton.setOnClickListener {

            val session =
                SupabaseClient.client.auth.currentSessionOrNull()

            android.util.Log.e(
                "MORP_SESSION",
                session?.user?.email ?: "NULL"
            )

            if (session == null) {

                Toast.makeText(
                    this,
                    "로그인/회원가입 해야 가능한 기능입니다.",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            startActivity(
                Intent(
                    this,
                    ProfileActivity::class.java
                )
            )
        }

        selectedCategory =
            intent.getStringExtra("selectedCategory") ?: ""

        selectedDetailScent =
            intent.getStringExtra("selectedDetailScent") ?: ""

        selectedTiming =
            intent.getStringExtra("selectedTiming") ?: ""

        selectedSubScent =
            intent.getStringExtra("selectedSubScent") ?: ""

        selectedColor =
            intent.getStringExtra("selectedColor") ?: "#6750A4"

        android.util.Log.e(
            "MORP_DETAIL_SCENT",
            "[$selectedDetailScent]"
        )

        android.util.Log.e(
            "MORP_CATEGORY",
            "[$selectedCategory]"
        )

        android.util.Log.e(
            "MORP_TIMING",
            "[$selectedTiming]"
        )

        android.util.Log.e(
            "MORP_SUB",
            "[$selectedSubScent]"
        )

        val resultTitleText =
            findViewById<TextView>(R.id.resultTitleText)

        val resultSummaryText =
            findViewById<TextView>(R.id.resultSummaryText)

        val preferenceCard =
            findViewById<LinearLayout>(R.id.preferenceCard)

        val loadingText =
            findViewById<TextView>(R.id.loadingText)

        val noResultText =
            findViewById<TextView>(R.id.noResultText)

        val recyclerView =
            findViewById<RecyclerView>(R.id.perfumeRecyclerView)

        val restartButton =
            findViewById<Button>(R.id.restartButton)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        resultTitleText.setTextColor(
            Color.parseColor("#2D1B4E")
        )

        restartButton.backgroundTintList =
            ColorStateList.valueOf(
                Color.parseColor(selectedColor)
            )

        val cardColor =
            when (selectedCategory) {
                "Citrus" -> "#FFF6D8"
                "Aquatic" -> "#E6F4FB"
                "Woody" -> "#F3E8DD"
                "Green" -> "#EAF6EA"
                "Musk" -> "#EEE8F9"
                "Floral" -> "#FCEAF2"
                "Fruity" -> "#FDEAEA"
                "Gourmand" -> "#F8EAD9"
                "Oriental" -> "#FAEBD8"
                else -> "#FAF7FE"
            }

        preferenceCard.setBackgroundColor(
            Color.parseColor(cardColor)
        )

        resultSummaryText.text =
            "주향 : $selectedCategory\n" +
                    "세부향 : $selectedDetailScent\n" +
                    "발향 시점 : $selectedTiming\n" +
                    "보조향 : $selectedSubScent"

        loadingText.visibility = View.VISIBLE

        recyclerView.visibility = View.GONE

        noResultText.visibility = View.GONE

        lifecycleScope.launch {

            try {

                android.util.Log.e(
                    "MORP_PARAMS",
                    "detail=$selectedDetailScent"
                )

                val response =
                    SupabaseClient.client.postgrest["perfumes"]
                        .select()
                android.util.Log.e(
                    "MORP_RAW_RESPONSE",
                    response.data
                )
                android.util.Log.e(
                    "MORP_RAW_RESPONSE",
                    response.data
                )

                val perfumes =
                    Json {
                        ignoreUnknownKeys = true
                    }.decodeFromString<List<RecommendedPerfumeResponse>>(
                        response.data
                    )
                android.util.Log.e(
                    "MORP_TOTAL_PERFUMES",
                    perfumes.size.toString()
                )

                val filteredPerfumes =
                    perfumes.filter {

                        val matched =
                            (it.top_note?.contains(selectedDetailScent) == true)
                                    ||
                                    (it.middle_note?.contains(selectedDetailScent) == true)
                                    ||
                                    (it.base_note?.contains(selectedDetailScent) == true)

                        if (matched) {

                            android.util.Log.e(
                                "MORP_MATCH",
                                it.perfume_name
                            )
                        }

                        matched

                    }.take(5)

                android.util.Log.e(
                    "MORP_FILTERED_COUNT",
                    filteredPerfumes.size.toString()
                )
                val historySession =
                    SupabaseClient.client.auth.currentSessionOrNull()

                if (
                    historySession != null &&
                    filteredPerfumes.isNotEmpty()
                ) {

                    try {

                        SupabaseClient.client.postgrest["recommendation_history"]
                            .insert(
                                RecommendationHistory(
                                    user_id = historySession.user?.id ?: "",
                                    category = selectedCategory,
                                    detail_scent = selectedDetailScent,
                                    timing = selectedTiming,
                                    sub_scent = selectedSubScent,
                                    recommended_perfumes =
                                        filteredPerfumes.joinToString("||") {
                                            "${it.brand} - ${it.perfume_name}"
                                        }
                                )
                            )

                        android.util.Log.e(
                            "MORP_HISTORY_SAVE",
                            "SUCCESS"
                        )

                    } catch (e: Exception) {

                        android.util.Log.e(
                            "MORP_HISTORY_ERROR",
                            e.stackTraceToString()
                        )
                    }
                }


                if (filteredPerfumes.isEmpty()) {
                    loadingText.visibility = View.GONE
                    recyclerView.visibility = View.GONE
                    noResultText.visibility = View.VISIBLE

                    noResultText.text =
                        "현재 취향과 일치하는 향수를 찾지 못했습니다."

                } else {

                    loadingText.visibility = View.GONE
                    noResultText.visibility = View.GONE
                    recyclerView.visibility = View.VISIBLE

                    recyclerView.adapter =
                        PerfumeAdapter(
                            filteredPerfumes.map {

                                RecommendedPerfumeItem(
                                    perfume_id = it.perfume_id,
                                    perfume_name = it.perfume_name,
                                    brand = it.brand,
                                    top_notes = it.top_note,
                                    middle_notes = it.middle_note,
                                    base_notes = it.base_note,
                                    mood = it.mood
                                )

                            }
                        )
                }

            } catch (e: Exception) {

                android.util.Log.e(
                    "MORP_ERROR",
                    e.stackTraceToString()
                )

                loadingText.visibility = View.GONE
                recyclerView.visibility = View.GONE
                noResultText.visibility = View.VISIBLE

                noResultText.text =
                    "추천 결과를 불러오지 못했습니다."
            }
        }

        restartButton.setOnClickListener {

            val intent =
                Intent(
                    this,
                    MainActivity::class.java
                )

            intent.flags =
                Intent.FLAG_ACTIVITY_CLEAR_TOP or
                        Intent.FLAG_ACTIVITY_NEW_TASK

            startActivity(intent)

            finish()
        }
    }
}