package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HistoryAdapter(
    private val historyList: List<HistoryRow>
) : RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    class ViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val historyDateText: TextView =
            itemView.findViewById(R.id.historyDateText)

        val historySummaryText: TextView =
            itemView.findViewById(R.id.historySummaryText)

        val recommendedPerfumesText: TextView =
            itemView.findViewById(R.id.recommendedPerfumesText)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_history,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val item =
            historyList[position]

        val formattedDate =
            item.created_at
                .replace("T", " ")
                .substring(0, 16)
                .replace("-", ".")

        holder.historyDateText.text =
            formattedDate

        holder.historySummaryText.text =
            "${item.category} - ${item.detail_scent} (${item.timing}) / ${item.sub_scent}"

        holder.recommendedPerfumesText.text =
            "추천 향수 정보 준비중"
    }

    override fun getItemCount(): Int =
        historyList.size
}