package com.example.myapplication

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.content.Intent
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TimingActivity : AppCompatActivity() {

    private var selectedCategory: String = ""
    private var selectedDetailScent: String = ""
    private var selectedColor: String = "#6750A4"
    private var selectedTiming: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_timing)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.timingLayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        selectedCategory = intent.getStringExtra("selectedCategory") ?: ""
        selectedDetailScent = intent.getStringExtra("selectedDetailScent") ?: ""
        selectedColor = intent.getStringExtra("selectedColor") ?: "#6750A4"

        val timingTitleText = findViewById<TextView>(R.id.timingTitleText)
        val selectedInfoText = findViewById<TextView>(R.id.selectedInfoText)

        val topNoteButton = findViewById<Button>(R.id.topNoteButton)
        val middleNoteButton = findViewById<Button>(R.id.middleNoteButton)
        val baseNoteButton = findViewById<Button>(R.id.baseNoteButton)
        val nextTimingButton = findViewById<Button>(R.id.nextTimingButton)

        val topNoteDescription = findViewById<TextView>(R.id.topNoteDescription)
        val middleNoteDescription = findViewById<TextView>(R.id.middleNoteDescription)
        val baseNoteDescription = findViewById<TextView>(R.id.baseNoteDescription)

        fun getCategoryKorean(category: String): String {
            return when (category) {
                "Citrus" -> "시트러스"
                "Green" -> "그린"
                "Fruity" -> "프루티"
                "Floral" -> "플로럴"
                "Musk" -> "머스크"
                "Aquatic" -> "아쿠아틱"
                "Gourmand" -> "구르망"
                "Oriental" -> "오리엔탈"
                "Woody" -> "우디"
                else -> category
            }
        }

        fun setButtonColor(button: Button, colorHex: String) {
            button.backgroundTintList = ColorStateList.valueOf(Color.parseColor(colorHex))
        }

        fun darkenColor(colorHex: String): String {
            return when (colorHex) {
                "#F4B400" -> "#D89C00"
                "#63A35C" -> "#4F8D48"
                "#E97A8D" -> "#D96579"
                "#B07AD9" -> "#9863C7"
                "#8E7CC3" -> "#7565AA"
                "#4FA3C7" -> "#3D89AA"
                "#C98A4A" -> "#B57635"
                "#A67B5B" -> "#8F6547"
                else -> "#4A3A68"
            }
        }

        timingTitleText.setTextColor(Color.parseColor("#2D1B4E"))
        selectedInfoText.setTextColor(Color.parseColor(selectedColor))
        selectedInfoText.text =
            "선택한 향(${getCategoryKorean(selectedCategory)} - $selectedDetailScent)이 언제 발향되었으면 좋겠나요?"

        fun getTimingButtonColors(colorHex: String): List<String> {
            return when (colorHex) {
                "#F4B400" -> listOf("#FFF4CC", "#FFE9A8", "#FFD97A") // Citrus
                "#63A35C" -> listOf("#E8F6E8", "#D8EFD8", "#CFECCF") // Green
                "#E97A8D" -> listOf("#FFE8EC", "#FFD6DC", "#FFC2CC") // Fruity
                "#B07AD9" -> listOf("#F4ECFB", "#E8D8F8", "#DCC5F3") // Floral
                "#8E7CC3" -> listOf("#F1ECFA", "#E6E0F8", "#D8CEF2") // Musk
                "#4FA3C7" -> listOf("#EAF7FB", "#D6EEF7", "#BCE3F0") // Aquatic
                "#C98A4A" -> listOf("#FAEBD8", "#F3D7B6", "#EBC89C") // Gourmand / Oriental
                "#A67B5B" -> listOf("#EFE2D7", "#E4D3C6", "#DFC9B8") // Woody
                else -> listOf("#EEE8F7", "#DDD2F0", "#CBB9E6")
            }
        }

        fun resetButtons() {
            val timingColors = getTimingButtonColors(selectedColor)

            setButtonColor(topNoteButton, timingColors[0])
            setButtonColor(middleNoteButton, timingColors[1])
            setButtonColor(baseNoteButton, timingColors[2])

            topNoteButton.setTextColor(Color.parseColor("#2D1B4E"))
            middleNoteButton.setTextColor(Color.parseColor("#2D1B4E"))
            baseNoteButton.setTextColor(Color.parseColor("#2D1B4E"))

            topNoteButton.text = "탑노트 ▼"
            middleNoteButton.text = "미들노트 ▼"
            baseNoteButton.text = "베이스노트 ▼"
        }

        fun hideAllDescriptions() {
            topNoteDescription.visibility = View.GONE
            middleNoteDescription.visibility = View.GONE
            baseNoteDescription.visibility = View.GONE
        }

        fun selectTiming(
            button: Button,
            description: TextView,
            timingValue: String,
            koreanLabel: String
        ) {
            selectedTiming = timingValue
            resetButtons()
            hideAllDescriptions()

            setButtonColor(button, darkenColor(selectedColor))
            button.setTextColor(Color.WHITE)
            button.text = "$koreanLabel ▲"
            description.visibility = View.VISIBLE
        }

        resetButtons()

        topNoteButton.setOnClickListener {
            selectTiming(topNoteButton, topNoteDescription, "Top", "탑노트")
        }

        middleNoteButton.setOnClickListener {
            selectTiming(middleNoteButton, middleNoteDescription, "Middle", "미들노트")
        }

        baseNoteButton.setOnClickListener {
            selectTiming(baseNoteButton, baseNoteDescription, "Base", "베이스노트")
        }

        nextTimingButton.setOnClickListener {
            if (selectedTiming.isEmpty()) {
                Toast.makeText(this, "발향 시점을 먼저 선택하세요.", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, SubScentActivity::class.java)
                intent.putExtra("selectedCategory", selectedCategory)
                intent.putExtra("selectedDetailScent", selectedDetailScent)
                intent.putExtra("selectedTiming", selectedTiming)
                intent.putExtra("selectedColor", selectedColor)
                startActivity(intent)
            }
        }
    }
}