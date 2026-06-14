package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

@Serializable
data class SavedPerfumeRow(
    val perfume_id: Int
)

@Serializable
data class FavoritePerfume(
    val perfume_id: Int,
    val perfume_name: String,
    val brand: String,
    val top_note: String? = null,
    val middle_note: String? = null,
    val base_note: String? = null,
    val mood: String? = null
)

class FavoriteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_favorite
        )

        val emptyText =
            findViewById<TextView>(
                R.id.emptyFavoriteText
            )

        val recyclerView =
            findViewById<RecyclerView>(
                R.id.favoriteRecyclerView
            )

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        lifecycleScope.launch {

            try {

                val user =
                    SupabaseClient.client.auth.currentUserOrNull()

                if (user == null) {

                    emptyText.visibility = View.VISIBLE
                    recyclerView.visibility = View.GONE

                    return@launch
                }

                val savedResponse =
                    SupabaseClient.client.postgrest["saved_perfumes"]
                        .select()

                val savedList =
                    kotlinx.serialization.json.Json {
                        ignoreUnknownKeys = true
                    }.decodeFromString<List<SavedPerfumeRow>>(
                        savedResponse.data
                    )

                val perfumeResponse =
                    SupabaseClient.client.postgrest["perfumes"]
                        .select()

                val perfumeList =
                    kotlinx.serialization.json.Json {
                        ignoreUnknownKeys = true
                    }.decodeFromString<List<FavoritePerfume>>(
                        perfumeResponse.data
                    )

                val favorites =
                    perfumeList.filter { perfume ->

                        savedList.any {
                            it.perfume_id == perfume.perfume_id
                        }
                    }

                if (favorites.isEmpty()) {

                    emptyText.visibility = View.VISIBLE
                    recyclerView.visibility = View.GONE

                } else {

                    emptyText.visibility = View.GONE
                    recyclerView.visibility = View.VISIBLE

                    recyclerView.adapter =
                        FavoriteAdapter(
                            favorites.map {
                                FavoriteItem(
                                    perfumeId = it.perfume_id,
                                    perfumeName = "${it.brand} - ${it.perfume_name}",
                                    topNote = it.top_note ?: "-",
                                    middleNote = it.middle_note ?: "-",
                                    baseNote = it.base_note ?: "-",
                                    mood = it.mood ?: "-"
                                )
                            }.toMutableList()
                        )
                }

            } catch (e: Exception) {

                emptyText.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
                emptyText.text =
                    "즐겨찾기를 불러오지 못했습니다."
            }
        }
    }
}