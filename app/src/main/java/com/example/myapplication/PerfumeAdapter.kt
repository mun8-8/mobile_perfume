package com.example.myapplication

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.widget.ImageView
import android.widget.Toast
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import io.github.jan.supabase.postgrest.query.filter.FilterOperator

@Serializable
data class SavedPerfume(
    val user_id: String,
    val perfume_id: Int
)

data class RecommendedPerfumeItem(
    val perfume_id: Long,
    val perfume_name: String,
    val brand: String,
    val top_notes: String?,
    val middle_notes: String?,
    val base_notes: String?,
    val mood: String?
)

class PerfumeAdapter(
    private val perfumeList: List<RecommendedPerfumeItem>
) : RecyclerView.Adapter<PerfumeAdapter.PerfumeViewHolder>() {

    class PerfumeViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val rankText: TextView =
            itemView.findViewById(R.id.rankText)

        val favoriteButton: ImageView =
            itemView.findViewById(R.id.favoriteButton)

        val perfumeNameText: TextView =
            itemView.findViewById(R.id.perfumeNameText)

        val brandText: TextView =
            itemView.findViewById(R.id.brandText)

        val topNoteText: TextView =
            itemView.findViewById(R.id.topNoteText)

        val middleNoteText: TextView =
            itemView.findViewById(R.id.middleNoteText)

        val baseNoteText: TextView =
            itemView.findViewById(R.id.baseNoteText)

        val moodText: TextView =
            itemView.findViewById(R.id.moodText)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PerfumeViewHolder {

        Log.e(
            "MORP_CREATE_VIEW",
            "ViewHolder Created"
        )

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_perfume,
                    parent,
                    false
                )

        return PerfumeViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: PerfumeViewHolder,
        position: Int
    ) {

        val perfume =
            perfumeList[position]

        Log.e(
            "MORP_PERFUME_ID",
            perfume.perfume_id.toString()
        )

        Log.e(
            "MORP_BIND",
            "${position} : ${perfume.perfume_name}"
        )

        val rankLabel =
            when (position) {
                0 -> "🥇 TOP 1"
                1 -> "🥈 TOP 2"
                2 -> "🥉 TOP 3"
                else -> "TOP ${position + 1}"
            }

        holder.rankText.text =
            rankLabel

        holder.perfumeNameText.text =
            perfume.perfume_name

        holder.brandText.text =
            perfume.brand

        holder.topNoteText.text =
            perfume.top_notes ?: "-"

        holder.middleNoteText.text =
            perfume.middle_notes ?: "-"

        holder.baseNoteText.text =
            perfume.base_notes ?: "-"

        holder.moodText.text =
            perfume.mood ?: "-"

        holder.itemView.setOnClickListener {

            val intent =
                Intent(
                    holder.itemView.context,
                    PerfumeDetailActivity::class.java
                )

            intent.putExtra(
                "perfume_name",
                perfume.perfume_name
            )

            intent.putExtra(
                "brand",
                perfume.brand
            )

            intent.putExtra(
                "top_notes",
                perfume.top_notes
            )

            intent.putExtra(
                "middle_notes",
                perfume.middle_notes
            )

            intent.putExtra(
                "base_notes",
                perfume.base_notes
            )

            intent.putExtra(
                "mood",
                perfume.mood
            )

            holder.itemView.context.startActivity(
                intent
            )
        }
        holder.favoriteButton.setOnClickListener {

            val session =
                SupabaseClient.client.auth.currentSessionOrNull()

            if (session == null) {

                Toast.makeText(
                    holder.itemView.context,
                    "로그인/회원가입 해야 가능한 기능입니다.",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val currentTag =
                holder.favoriteButton.tag as? Boolean ?: false

            val newState =
                !currentTag

            holder.favoriteButton.tag =
                newState

            if (newState) {

                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        SupabaseClient.client.postgrest["saved_perfumes"]
                            .insert(
                                SavedPerfume(
                                    user_id = session.user?.id ?: return@launch,
                                    perfume_id = perfume.perfume_id.toInt()
                                )
                            )
                        Log.e(
                            "MORP_SAVE_SUCCESS",
                            perfume.perfume_name
                        )
                    } catch (e: Exception) {
                        Log.e(
                            "MORP_SAVE_ERROR",
                            e.stackTraceToString()
                        )
                    }
                }

                holder.favoriteButton.setImageResource(
                    android.R.drawable.btn_star_big_on
                )

            }
            else {

                CoroutineScope(Dispatchers.IO).launch {

                    try {

                        SupabaseClient.client.postgrest["saved_perfumes"]
                            .delete {

                                filter {
                                    eq(
                                        "user_id",
                                        session.user?.id ?: return@launch
                                    )

                                    eq(
                                        "perfume_id",
                                        perfume.perfume_id.toInt()
                                    )
                                }
                            }

                        Log.e(
                            "MORP_DELETE_SUCCESS",
                            perfume.perfume_name
                        )

                    } catch (e: Exception) {

                        Log.e(
                            "MORP_DELETE_ERROR",
                            e.stackTraceToString()
                        )
                    }
                }

                holder.favoriteButton.setImageResource(
                    android.R.drawable.btn_star_big_off
                )
            }
        }
    }

    override fun getItemCount(): Int {

        Log.e(
            "MORP_ITEM_COUNT",
            perfumeList.size.toString()
        )

        return perfumeList.size
    }
}