package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class HistoryRow(
    val category: String,
    val detail_scent: String,
    val timing: String,
    val sub_scent: String,
    val created_at: String
)

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_history
        )

        val emptyText =
            findViewById<TextView>(
                R.id.emptyHistoryText
            )

        val recyclerView =
            findViewById<RecyclerView>(
                R.id.historyRecyclerView
            )

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        lifecycleScope.launch {

            try {

                val response =
                    SupabaseClient.client.postgrest["recommendation_history"]
                        .select()

                val historyList =
                    Json {
                        ignoreUnknownKeys = true
                    }.decodeFromString<List<HistoryRow>>(
                        response.data
                    )

                if (historyList.isEmpty()) {

                    emptyText.visibility =
                        View.VISIBLE

                    recyclerView.visibility =
                        View.GONE

                } else {

                    emptyText.visibility =
                        View.GONE

                    recyclerView.visibility =
                        View.VISIBLE

                    recyclerView.adapter =
                        HistoryAdapter(
                            historyList
                        )
                }

            } catch (e: Exception) {

                android.util.Log.e(
                    "MORP_HISTORY_ERROR",
                    e.stackTraceToString()
                )

                emptyText.text =
                    "추천 기록을 불러오지 못했습니다."
            }
        }
    }
}