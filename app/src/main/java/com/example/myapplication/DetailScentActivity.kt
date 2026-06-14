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

class DetailScentActivity : AppCompatActivity() {

    private var selectedDetailScent: String = ""
    private var selectedCategory: String = ""
    private var selectedColor: String = "#6750A4"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail_scent)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detailScentLayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        selectedCategory = intent.getStringExtra("selectedCategory") ?: ""
        selectedColor = intent.getStringExtra("selectedColor") ?: "#6750A4"

        val detailTitleText = findViewById<TextView>(R.id.detailTitleText)
        val selectedCategoryText = findViewById<TextView>(R.id.selectedCategoryText)

        val scentButton1 = findViewById<Button>(R.id.scentButton1)
        val scentButton2 = findViewById<Button>(R.id.scentButton2)
        val scentButton3 = findViewById<Button>(R.id.scentButton3)
        val scentButton4 = findViewById<Button>(R.id.scentButton4)

        val scentDescription1 = findViewById<TextView>(R.id.scentDescription1)
        val scentDescription2 = findViewById<TextView>(R.id.scentDescription2)
        val scentDescription3 = findViewById<TextView>(R.id.scentDescription3)
        val scentDescription4 = findViewById<TextView>(R.id.scentDescription4)

        val nextDetailButton = findViewById<Button>(R.id.nextDetailButton)

        fun setButtonColor(button: Button, colorHex: String) {
            button.backgroundTintList = ColorStateList.valueOf(Color.parseColor(colorHex))
        }

        fun getCategoryKorean(category: String): String {
            return when (category) {
                "Citrus" -> "시트러스"
                "Green" -> "그린"
                "Fruity" -> "프루티"
                "Floral" -> "플로럴"
                "Woody" -> "우디"
                "Musk" -> "머스크"
                "Gourmand" -> "구르망"
                "Aquatic" -> "아쿠아틱"
                "Oriental" -> "오리엔탈"
                else -> category
            }
        }

        fun getScentButtonColors(category: String): List<String> {
            return when (category) {
                "Citrus" -> listOf("#FFF4CC", "#FFE9A8", "#FFD97A", "#F6D96B")
                "Green" -> listOf("#E8F6E8", "#D8EFD8", "#CFECCF", "#BFE3BF")
                "Fruity" -> listOf("#FFE8EC", "#FFD6DC", "#FFC2CC", "#F7B8C4")
                "Floral" -> listOf("#F4ECFB", "#E8D8F8", "#DCC5F3", "#D7BDEB")
                "Woody" -> listOf("#EFE2D7", "#E4D3C6", "#DFC9B8", "#D4B9A3")
                "Musk" -> listOf("#F1ECFA", "#E6E0F8", "#D8CEF2", "#C9BCEB")
                "Gourmand" -> listOf("#FAEBD8", "#F3D7B6", "#EBC89C", "#DEB784")
                "Aquatic" -> listOf("#EAF7FB", "#D6EEF7", "#BCE3F0", "#A6D8EA")
                "Oriental" -> listOf("#FAEBD8", "#F3D7B6", "#EBC89C", "#DEB784")
                else -> listOf("#EEE8F7", "#DDD2F0", "#CBB9E6", "#B79CDA")
            }
        }

        fun darkenColor(colorHex: String): String {
            return when (colorHex) {
                "#F4B400" -> "#D89C00"
                "#63A35C" -> "#4F8D48"
                "#E97A8D" -> "#D96579"
                "#B07AD9" -> "#9863C7"
                "#A67B5B" -> "#8F6547"
                "#8E7CC3" -> "#7565AA"
                "#C98A4A" -> "#B57635"
                "#4FA3C7" -> "#3D89AA"
                else -> "#4A3A68"
            }
        }

        fun getScentDescriptions(category: String): List<String> {
            return when (category) {
                "Citrus" -> listOf(
                    "\uD83C\uDF4B 레몬 (Lemon): 상큼하고 톡 쏘는 새콤 산뜻한 향",
                    "\uD83C\uDF4A 오렌지 (Orange): 달콤하고 부드러운 시트러스 향",
                    "\uD83C\uDF4A 자몽 (Grapefruit): 상큼하면서도 살짝 쌉싸름한 향",
                    "\uD83C\uDF48 베르가못 (Bergamot): 귤 계열의 향에 은은하고 산뜻함이 더해진 향"
                )
                "Green" -> listOf(
                    "\uD83C\uDF3F풀잎: 갓 자른 잔디처럼 싱그러운 향",
                    "\uD83C\uDF8D대나무: 맑고 수분감있는 꺠끗한 자연의 향",
                    "\uD83C\uDF75녹차: 부드럽고 차분한 잎차 느낌의 향",
                    "\uD83C\uDF43무화과 잎: 싱그러운 잎사귀 느낌과 은은한 달콤함이 있는 향"
                )
                "Fruity" -> listOf(
                    "\uD83C\uDF51복숭아 (Peach): 달콤하고 부드러운 과일 향",
                    "\uD83C\uDF4E사과 (Apple): 산뜻하고 깨끗한 과일 향",
                    "\uD83C\uDF50배 (Pear): 맑고 촉촉한 느낌의 달콤한 향",
                    "\uD83E\uDED0베리 (Berry): 상큼하고 발랄한 과일 향"
                )
                "Floral" -> listOf(
                    "\uD83C\uDF39 장미 (Rose): 은은하고 부드러운 꽃 향",
                    "\uD83C\uDF38 자스민 (Jasmine): 진하고 달콤한 꽃 향",
                    "\uD83E\uDD0D 백합 (Lily): 깨끗하고 은은한 꽃 향",
                    "\uD83C\uDF3C 일랑일랑 (Ylang-Ylang): 달콤하고 이국적인 열대 꽃 향"
                )
                "Woody" -> listOf(
                    "\uD83C\uDF32 샌달우드 (Sandalwood): 부드럽고 따뜻한 나무 향",
                    "\uD83C\uDF33 시더우드 (Cedarwood): 깔끔하고 드라이한 목재 향",
                    "\uD83C\uDF32 베티버 (Vetiver): 흙내음이 살짝 도는 깊은 향",
                    "\uD83C\uDF3F패출리 (Patchouli): 짙고 묵직한 흙내음의 향"
                )
                "Musk" -> listOf(
                    "\uD83C\uFE0F화이트 머스크 (White Musk): 깨끗한 비누향처럼 느껴지는 부드러운 향",
                    "\uD83E\uDEE7 클린 머스크 (Clean Musk): 막 샤워하고 나온 듯한 깨끗한 향",
                    "\uD83D\uDD25 앰버 머스크 (Amber Musk) : 따뜻하고 깊이 있는 머스크 향",
                    "\uD83C\uDF19 파우더리 머스크 (Powdery Musk) : 포근한 파우더 느낌의 향"
                )
                "Gourmand" -> listOf(
                    "\uD83C\uDF66 바닐라 (Vanilla): 달콤하고 부드러운 크림 향",
                    "\uD83C\uDF6B 초콜릿 (Chocolate): 진하고 달콤한 코코아 향",
                    "\uD83C\uDF6F 카라멜 (Caramel): 달달하고 따뜻한 설탕 향",
                    "☕ 커피 (Coffee) : 쌉싸름하면서 깊은 달콤함의 향"
                )
                "Aquatic" -> listOf(
                    "\uD83E\uDEB8 씨 솔트 (Sea Salt): 소금기가 섞인 짭조름하고 시원한 바다 향",
                    "\uD83D\uDCA7 워터 노트 (Water Note): 맑고 깨끗한 물의 향",
                    "\uD83C\uDF2C\uFE0F 오존 (Ozone): 맑은 공기처럼 청량하고 상쾌한 향",
                    "\uD83C\uDF0A 마린 노트 (Marine Note): 바다 바람처럼 시원하고 청량한 향"
                )
                "Oriental" -> listOf(
                    "\uD83C\uDF19 앰버 (Amber): 따뜻하고 달콤한 느낌의 향",
                    "\uD83C\uDF3F 인센스 (Incense): 신비롭고 스모키한 향",
                    "\uD83E\uDEB5 스파이스 (Spice): 이국적이고 깊이 있는 향",
                    "\uD83D\uDD25 레진 (Resin) : 묵직하고 진한 수지 계열의 향"
                )
                else -> listOf("", "", "", "")
            }
        }

        detailTitleText.setTextColor(Color.parseColor("#2D1B4E"))
        selectedCategoryText.setTextColor(Color.parseColor(selectedColor))
        selectedCategoryText.text = "선택한 계열: ${getCategoryKorean(selectedCategory)}"

        when (selectedCategory) {
            "Citrus" -> {
                scentButton1.text = "레몬"
                scentButton2.text = "오렌지"
                scentButton3.text = "자몽"
                scentButton4.text = "베르가못"
            }
            "Green" -> {
                scentButton1.text = "풀잎"
                scentButton2.text = "대나무"
                scentButton3.text = "녹차"
                scentButton4.text = "무화과 잎"
            }
            "Fruity" -> {
                scentButton1.text = "복숭아"
                scentButton2.text = "사과"
                scentButton3.text = "배"
                scentButton4.text = "베리"
            }
            "Floral" -> {
                scentButton1.text = "장미"
                scentButton2.text = "자스민"
                scentButton3.text = "백합"
                scentButton4.text = "일랑일랑"
            }
            "Woody" -> {
                scentButton1.text = "샌달우드"
                scentButton2.text = "시더우드"
                scentButton3.text = "베티버"
                scentButton4.text = "패출리"
            }
            "Musk" -> {
                scentButton1.text = "화이트 머스크"
                scentButton2.text = "클린 머스크"
                scentButton3.text = "엠버 머스크"
                scentButton4.text = "파우더리 머스크"
            }
            "Gourmand" -> {
                scentButton1.text = "바닐라"
                scentButton2.text = "초콜릿"
                scentButton3.text = "캐러멜"
                scentButton4.text = "커피"
            }
            "Aquatic" -> {
                scentButton1.text = "씨 솔트"
                scentButton2.text = "워터"
                scentButton3.text = "오존"
                scentButton4.text = "마린 노트"
            }
            "Oriental" -> {
                scentButton1.text = "앰버"
                scentButton2.text = "인센스"
                scentButton3.text = "스파이스"
                scentButton4.text = "레진"
            }
        }

        val descriptions = getScentDescriptions(selectedCategory)
        scentDescription1.text = descriptions[0]
        scentDescription2.text = descriptions[1]
        scentDescription3.text = descriptions[2]
        scentDescription4.text = descriptions[3]

        fun resetButtons() {
            val buttonColors = getScentButtonColors(selectedCategory)

            setButtonColor(scentButton1, buttonColors[0])
            setButtonColor(scentButton2, buttonColors[1])
            setButtonColor(scentButton3, buttonColors[2])
            setButtonColor(scentButton4, buttonColors[3])

            scentButton1.setTextColor(Color.parseColor("#2D1B4E"))
            scentButton2.setTextColor(Color.parseColor("#2D1B4E"))
            scentButton3.setTextColor(Color.parseColor("#2D1B4E"))
            scentButton4.setTextColor(Color.parseColor("#2D1B4E"))
        }

        fun hideAllDescriptions() {
            scentDescription1.visibility = View.GONE
            scentDescription2.visibility = View.GONE
            scentDescription3.visibility = View.GONE
            scentDescription4.visibility = View.GONE
        }

        fun selectScent(button: Button, description: TextView, scentName: String) {
            selectedDetailScent = scentName
            resetButtons()
            hideAllDescriptions()

            setButtonColor(button, darkenColor(selectedColor))
            button.setTextColor(Color.WHITE)
            description.visibility = View.VISIBLE
        }

        resetButtons()

        scentButton1.setOnClickListener {
            selectScent(scentButton1, scentDescription1, scentButton1.text.toString())
        }

        scentButton2.setOnClickListener {
            selectScent(scentButton2, scentDescription2, scentButton2.text.toString())
        }

        scentButton3.setOnClickListener {
            selectScent(scentButton3, scentDescription3, scentButton3.text.toString())
        }

        scentButton4.setOnClickListener {
            selectScent(scentButton4, scentDescription4, scentButton4.text.toString())
        }

        nextDetailButton.setOnClickListener {
            if (selectedDetailScent.isEmpty()) {
                Toast.makeText(this, "세부 향을 먼저 선택하세요.", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, TimingActivity::class.java)
                intent.putExtra("selectedCategory", selectedCategory)
                intent.putExtra("selectedDetailScent", selectedDetailScent)
                intent.putExtra("selectedColor", selectedColor)
                startActivity(intent)
            }
        }
    }
}