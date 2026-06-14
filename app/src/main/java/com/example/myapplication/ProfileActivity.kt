package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Button
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import io.github.jan.supabase.auth.auth
import kotlinx.coroutines.launch
import android.widget.TextView

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_profile
        )

        val favoriteButton =
            findViewById<Button>(
                R.id.favoriteListButton
            )

        favoriteButton.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    FavoriteActivity::class.java
                )
            )
        }

        val historyButton =
            findViewById<Button>(
                R.id.historyButton
            )

        historyButton.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    HistoryActivity::class.java
                )
            )
        }

        val profileEmail =
            findViewById<TextView>(
                R.id.profileEmail
            )

        val user =
            SupabaseClient.client.auth.currentUserOrNull()

        profileEmail.text =
            user?.email ?: "로그인 정보 없음"

        val logoutButton =
            findViewById<Button>(
                R.id.logoutButton
            )

        logoutButton.setOnClickListener {
            lifecycleScope.launch {
                try {
                    SupabaseClient.client.auth.signOut()
                    Toast.makeText(
                        this@ProfileActivity,
                        "로그아웃되었습니다.",
                        Toast.LENGTH_SHORT
                    ).show()
                    startActivity(
                        Intent(
                            this@ProfileActivity,
                            MainActivity::class.java
                        )
                    )

                    finish()
                } catch (e: Exception) {
                    Toast.makeText(
                        this@ProfileActivity,
                        "로그아웃 실패",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}