package com.example.myapplication

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.content.Intent
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SubScentActivity : AppCompatActivity() {

    private var selectedCategory: String = ""
    private var selectedDetailScent: String = ""
    private var selectedTiming: String = ""
    private var selectedColor: String = "#6750A4"
    private var selectedSubScent: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sub_scent)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.subScentLayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        selectedCategory = intent.getStringExtra("selectedCategory") ?: ""
        selectedDetailScent = intent.getStringExtra("selectedDetailScent") ?: ""
        selectedTiming = intent.getStringExtra("selectedTiming") ?: ""
        selectedColor = intent.getStringExtra("selectedColor") ?: "#6750A4"

        val subScentTitleText = findViewById<TextView>(R.id.subScentTitleText)
        val subScentInfoText = findViewById<TextView>(R.id.subScentInfoText)

        val muskButton = findViewById<Button>(R.id.muskButton)
        val powderyButton = findViewById<Button>(R.id.powderyButton)
        val woodyButton = findViewById<Button>(R.id.woodyButton)
        val citrusButton = findViewById<Button>(R.id.citrusButton)
        val orientalButton = findViewById<Button>(R.id.orientalButton)
        val greenButton = findViewById<Button>(R.id.greenButton)
        val nextSubScentButton = findViewById<Button>(R.id.nextSubScentButton)

        val muskDescription = findViewById<TextView>(R.id.muskDescription)
        val powderyDescription = findViewById<TextView>(R.id.powderyDescription)
        val woodyDescription = findViewById<TextView>(R.id.woodyDescription)
        val citrusDescription = findViewById<TextView>(R.id.citrusDescription)
        val orientalDescription = findViewById<TextView>(R.id.orientalDescription)
        val greenDescription = findViewById<TextView>(R.id.greenDescription)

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

        fun getTimingKorean(timing: String): String {
            return when (timing) {
                "Top" -> "탑노트"
                "Middle" -> "미들노트"
                "Base" -> "베이스노트"
                else -> timing
            }
        }

        fun setButtonColor(button: Button, colorHex: String) {
            button.backgroundTintList = ColorStateList.valueOf(Color.parseColor(colorHex))
        }

        fun getSubScentBaseColor(subScent: String): String {
            return when (subScent) {
                "Musk" -> "#E6E0F8"
                "Powdery" -> "#EEE8F7"
                "Woody" -> "#EFE2D7"
                "Citrus" -> "#FFF4CC"
                "Oriental" -> "#FAEBD8"
                "Green" -> "#E8F6E8"
                else -> "#EEE8F7"
            }
        }

        fun getSubScentSelectedColor(subScent: String): String {
            return when (subScent) {
                "Musk" -> "#7565AA"
                "Powdery" -> "#8E7CC3"
                "Woody" -> "#8F6547"
                "Citrus" -> "#D89C00"
                "Oriental" -> "#B57635"
                "Green" -> "#4F8D48"
                else -> "#4A3A68"
            }
        }

        subScentTitleText.setTextColor(Color.parseColor("#2D1B4E"))
        subScentInfoText.setTextColor(Color.parseColor(selectedColor))
        subScentInfoText.text =
            "선택한 향(${getCategoryKorean(selectedCategory)} - $selectedDetailScent / ${getTimingKorean(selectedTiming)})과 함께 어떤 보조향이 느껴지면 좋겠나요?"

        fun resetButtons() {
            setButtonColor(muskButton, getSubScentBaseColor("Musk"))
            setButtonColor(powderyButton, getSubScentBaseColor("Powdery"))
            setButtonColor(woodyButton, getSubScentBaseColor("Woody"))
            setButtonColor(citrusButton, getSubScentBaseColor("Citrus"))
            setButtonColor(orientalButton, getSubScentBaseColor("Oriental"))
            setButtonColor(greenButton, getSubScentBaseColor("Green"))

            muskButton.setTextColor(Color.parseColor("#2D1B4E"))
            powderyButton.setTextColor(Color.parseColor("#2D1B4E"))
            woodyButton.setTextColor(Color.parseColor("#2D1B4E"))
            citrusButton.setTextColor(Color.parseColor("#2D1B4E"))
            orientalButton.setTextColor(Color.parseColor("#2D1B4E"))
            greenButton.setTextColor(Color.parseColor("#2D1B4E"))

            muskButton.text = "머스크 ▼"
            powderyButton.text = "파우더리 ▼"
            woodyButton.text = "우디 ▼"
            citrusButton.text = "시트러스 ▼"
            orientalButton.text = "오리엔탈 ▼"
            greenButton.text = "그린 ▼"
        }

        fun hideAllDescriptions() {
            muskDescription.visibility = View.GONE
            powderyDescription.visibility = View.GONE
            woodyDescription.visibility = View.GONE
            citrusDescription.visibility = View.GONE
            orientalDescription.visibility = View.GONE
            greenDescription.visibility = View.GONE
        }

        fun hideSelectedMainCategoryFromSubScent() {
            when (selectedCategory) {
                "Musk" -> {
                    muskButton.visibility = View.GONE
                    muskDescription.visibility = View.GONE
                }
                "Woody" -> {
                    woodyButton.visibility = View.GONE
                    woodyDescription.visibility = View.GONE
                }
                "Citrus" -> {
                    citrusButton.visibility = View.GONE
                    citrusDescription.visibility = View.GONE
                }
                "Green" -> {
                    greenButton.visibility = View.GONE
                    greenDescription.visibility = View.GONE
                }
            }
        }

        fun selectSubScent(
            button: Button,
            description: TextView,
            subScentValue: String,
            koreanLabel: String
        ) {
            selectedSubScent = subScentValue
            resetButtons()
            hideAllDescriptions()
            hideSelectedMainCategoryFromSubScent()

            setButtonColor(button, getSubScentSelectedColor(subScentValue))
            button.setTextColor(Color.WHITE)
            button.text = "$koreanLabel ▲"
            description.visibility = View.VISIBLE
        }

        resetButtons()
        hideSelectedMainCategoryFromSubScent()

        muskButton.setOnClickListener {
            selectSubScent(muskButton, muskDescription, "Musk", "머스크")
        }

        powderyButton.setOnClickListener {
            selectSubScent(powderyButton, powderyDescription, "Powdery", "파우더리")
        }

        woodyButton.setOnClickListener {
            selectSubScent(woodyButton, woodyDescription, "Woody", "우디")
        }

        citrusButton.setOnClickListener {
            selectSubScent(citrusButton, citrusDescription, "Citrus", "시트러스")
        }

        orientalButton.setOnClickListener {
            selectSubScent(orientalButton, orientalDescription, "Oriental", "오리엔탈")
        }

        greenButton.setOnClickListener {
            selectSubScent(greenButton, greenDescription, "Green", "그린")
        }

        nextSubScentButton.setOnClickListener {
            if (selectedSubScent.isEmpty()) {
                Toast.makeText(this, "보조향을 먼저 선택하세요.", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("selectedCategory", selectedCategory)
                intent.putExtra("selectedDetailScent", selectedDetailScent)
                intent.putExtra("selectedTiming", selectedTiming)
                intent.putExtra("selectedSubScent", selectedSubScent)
                intent.putExtra("selectedColor", selectedColor)
                startActivity(intent)
            }
        }
    }
}