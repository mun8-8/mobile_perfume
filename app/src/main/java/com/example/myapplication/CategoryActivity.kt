package com.example.myapplication

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CategoryActivity : AppCompatActivity() {

    private var selectedCategory: String = ""
    private var selectedColorHex: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_category)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.categoryLayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val citrusButton = findViewById<Button>(R.id.citrusButton)
        val greenButton = findViewById<Button>(R.id.greenButton)
        val fruityButton = findViewById<Button>(R.id.fruityButton)
        val floralButton = findViewById<Button>(R.id.floralButton)
        val muskButton = findViewById<Button>(R.id.muskButton)
        val aquaticButton = findViewById<Button>(R.id.aquaticButton)
        val gourmandButton = findViewById<Button>(R.id.gourmandButton)
        val orientalButton = findViewById<Button>(R.id.orientalButton)
        val woodyButton = findViewById<Button>(R.id.woodyButton)
        val nextButton = findViewById<Button>(R.id.nextButton)

        val citrusDescription = findViewById<TextView>(R.id.citrusDescription)
        val greenDescription = findViewById<TextView>(R.id.greenDescription)
        val fruityDescription = findViewById<TextView>(R.id.fruityDescription)
        val floralDescription = findViewById<TextView>(R.id.floralDescription)
        val muskDescription = findViewById<TextView>(R.id.muskDescription)
        val aquaticDescription = findViewById<TextView>(R.id.aquaticDescription)
        val gourmandDescription = findViewById<TextView>(R.id.gourmandDescription)
        val orientalDescription = findViewById<TextView>(R.id.orientalDescription)
        val woodyDescription = findViewById<TextView>(R.id.woodyDescription)

        fun setButtonColor(button: Button, colorHex: String) {
            button.backgroundTintList = ColorStateList.valueOf(Color.parseColor(colorHex))
        }

        fun resetButtons() {
            setButtonColor(citrusButton, "#FFE9A8")
            setButtonColor(greenButton, "#CFECCF")
            setButtonColor(fruityButton, "#FFD6DC")
            setButtonColor(floralButton, "#E8D8F8")
            setButtonColor(muskButton, "#E6E0F8")
            setButtonColor(aquaticButton, "#D6EEF7")
            setButtonColor(gourmandButton, "#F3D7B6")
            setButtonColor(orientalButton, "#E9CFAE")
            setButtonColor(woodyButton, "#DFC9B8")

            citrusButton.setTextColor(Color.parseColor("#2D1B4E"))
            greenButton.setTextColor(Color.parseColor("#2D1B4E"))
            fruityButton.setTextColor(Color.parseColor("#2D1B4E"))
            floralButton.setTextColor(Color.parseColor("#2D1B4E"))
            muskButton.setTextColor(Color.parseColor("#2D1B4E"))
            aquaticButton.setTextColor(Color.parseColor("#2D1B4E"))
            gourmandButton.setTextColor(Color.parseColor("#2D1B4E"))
            orientalButton.setTextColor(Color.parseColor("#2D1B4E"))
            woodyButton.setTextColor(Color.parseColor("#2D1B4E"))

            citrusButton.text = "시트러스 ▼"
            greenButton.text = "그린 ▼"
            fruityButton.text = "프루티 ▼"
            floralButton.text = "플로럴 ▼"
            muskButton.text = "머스크 ▼"
            aquaticButton.text = "아쿠아틱 ▼"
            gourmandButton.text = "구르망 ▼"
            orientalButton.text = "오리엔탈 ▼"
            woodyButton.text = "우디 ▼"
        }

        fun hideAllDescriptions() {
            citrusDescription.visibility = View.GONE
            greenDescription.visibility = View.GONE
            fruityDescription.visibility = View.GONE
            floralDescription.visibility = View.GONE
            muskDescription.visibility = View.GONE
            aquaticDescription.visibility = View.GONE
            gourmandDescription.visibility = View.GONE
            orientalDescription.visibility = View.GONE
            woodyDescription.visibility = View.GONE
        }

        fun selectCategory(
            button: Button,
            description: TextView,
            category: String,
            koreanLabel: String,
            selectedColorHexParam: String
        ) {
            selectedCategory = category
            selectedColorHex = selectedColorHexParam

            resetButtons()
            hideAllDescriptions()

            setButtonColor(button, selectedColorHexParam)
            button.setTextColor(Color.WHITE)
            button.text = "$koreanLabel ▲"
            description.visibility = View.VISIBLE
        }

        resetButtons()

        citrusButton.setOnClickListener {
            selectCategory(citrusButton, citrusDescription, "Citrus", "시트러스", "#F4B400")
        }

        greenButton.setOnClickListener {
            selectCategory(greenButton, greenDescription, "Green", "그린", "#63A35C")
        }

        fruityButton.setOnClickListener {
            selectCategory(fruityButton, fruityDescription, "Fruity", "프루티", "#E97A8D")
        }

        floralButton.setOnClickListener {
            selectCategory(floralButton, floralDescription, "Floral", "플로럴", "#B07AD9")
        }

        muskButton.setOnClickListener {
            selectCategory(muskButton, muskDescription, "Musk", "머스크", "#8E7CC3")
        }

        aquaticButton.setOnClickListener {
            selectCategory(aquaticButton, aquaticDescription, "Aquatic", "아쿠아틱", "#4FA3C7")
        }

        gourmandButton.setOnClickListener {
            selectCategory(gourmandButton, gourmandDescription, "Gourmand", "구르망", "#C98A4A")
        }

        orientalButton.setOnClickListener {
            selectCategory(orientalButton, orientalDescription, "Oriental", "오리엔탈", "#C98A4A")
        }

        woodyButton.setOnClickListener {
            selectCategory(woodyButton, woodyDescription, "Woody", "우디", "#A67B5B")
        }

        nextButton.setOnClickListener {
            if (selectedCategory.isEmpty()) {
                Toast.makeText(this, "주향을 먼저 선택하세요.", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, DetailScentActivity::class.java)
                intent.putExtra("selectedCategory", selectedCategory)
                intent.putExtra("selectedColor", selectedColorHex)
                startActivity(intent)
            }
        }
    }
}