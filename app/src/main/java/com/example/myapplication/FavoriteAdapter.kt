package com.example.myapplication

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.util.Log
import android.widget.Toast
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

data class FavoriteItem(
    val perfumeId: Int,
    val perfumeName: String,
    val topNote: String = "-",
    val middleNote: String = "-",
    val baseNote: String = "-",
    val mood: String = "-"
)

class FavoriteAdapter(
    private val favoriteList: MutableList<FavoriteItem>
) : RecyclerView.Adapter<FavoriteAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val perfumeNameText: TextView =
            itemView.findViewById(R.id.favoritePerfumeName)

        val detailLayout: LinearLayout =
            itemView.findViewById(R.id.detailLayout)

        val topNoteText: TextView =
            itemView.findViewById(R.id.topNoteText)

        val middleNoteText: TextView =
            itemView.findViewById(R.id.middleNoteText)

        val baseNoteText: TextView =
            itemView.findViewById(R.id.baseNoteText)

        val moodText: TextView =
            itemView.findViewById(R.id.moodText)

        val googleButton: Button =
            itemView.findViewById(R.id.googleButton)

        val removeFavoriteButton: Button =
            itemView.findViewById(R.id.removeFavoriteButton)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_favorite,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val perfume = favoriteList[position]

        holder.perfumeNameText.text =
            "⭐ ${perfume.perfumeName}"

        holder.topNoteText.text =
            "Top Note : ${perfume.topNote}"

        holder.middleNoteText.text =
            "Middle Note : ${perfume.middleNote}"

        holder.baseNoteText.text =
            "Base Note : ${perfume.baseNote}"

        holder.moodText.text =
            "Mood : ${perfume.mood}"

        holder.perfumeNameText.setOnClickListener {

            holder.detailLayout.visibility =
                if (holder.detailLayout.visibility == View.VISIBLE)
                    View.GONE
                else
                    View.VISIBLE
        }

        holder.googleButton.setOnClickListener {

            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(
                    "https://www.google.com/search?q=${perfume.perfumeName} 향수"
                )
            )

            holder.itemView.context.startActivity(intent)
        }

        holder.removeFavoriteButton.setOnClickListener {

            val session =
                SupabaseClient.client.auth.currentSessionOrNull()

            if (session == null) return@setOnClickListener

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
                                    perfume.perfumeId
                                )
                            }
                        }

                    (holder.itemView.context as android.app.Activity)
                        .runOnUiThread {

                            favoriteList.removeAt(position)

                            notifyItemRemoved(position)

                            Toast.makeText(
                                holder.itemView.context,
                                "즐겨찾기 제거 완료",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                    Log.e(
                        "MORP_FAVORITE_DELETE",
                        perfume.perfumeName
                    )

                } catch (e: Exception) {

                    Log.e(
                        "MORP_FAVORITE_DELETE_ERROR",
                        e.stackTraceToString()
                    )
                }
            }
        }
    }

    override fun getItemCount(): Int =
        favoriteList.size
}