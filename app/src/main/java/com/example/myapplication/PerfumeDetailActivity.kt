package com.example.myapplication

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.net.Uri

class PerfumeDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_perfume_detail)

        val perfumeName =
            intent.getStringExtra("perfume_name") ?: ""

        val brand =
            intent.getStringExtra("brand") ?: ""

        val topNotes =
            intent.getStringExtra("top_notes") ?: ""

        val middleNotes =
            intent.getStringExtra("middle_notes") ?: ""

        val baseNotes =
            intent.getStringExtra("base_notes") ?: ""

        val mood =
            intent.getStringExtra("mood") ?: ""

        val perfumeNameText =
            findViewById<TextView>(R.id.detailPerfumeName)

        perfumeNameText.text =
            perfumeName

        perfumeNameText.setOnClickListener {

            val query =
                "$perfumeName $brand"

            val intent =
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(
                        "https://www.google.com/search?q=" +
                                java.net.URLEncoder.encode(
                                    query,
                                    "UTF-8"
                                )
                    )
                )

            startActivity(intent)
        }

        findViewById<TextView>(R.id.detailBrand).text =
            brand

        findViewById<TextView>(R.id.detailTop).text =
            topNotes

        findViewById<TextView>(R.id.detailMiddle).text =
            middleNotes

        findViewById<TextView>(R.id.detailBase).text =
            baseNotes

        findViewById<TextView>(R.id.detailMood).text =
            mood
    }
}