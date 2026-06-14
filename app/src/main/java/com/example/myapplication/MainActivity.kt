package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import io.github.jan.supabase.auth.auth

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val loginOrProfileButton =
            findViewById<Button>(R.id.loginOrProfileButton)

        val session =
            SupabaseClient.client.auth.currentSessionOrNull()

        if (session != null) {
            loginOrProfileButton.text = "프로필"
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        val startButton = findViewById<Button>(R.id.startButton)

        startButton.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )
        }

        loginOrProfileButton.setOnClickListener {

            val currentSession =
                SupabaseClient.client.auth.currentSessionOrNull()

            if (currentSession == null) {

                startActivity(
                    Intent(
                        this,
                        LoginActivity::class.java
                    )
                )

            } else {

                startActivity(
                    Intent(
                        this,
                        ProfileActivity::class.java
                    )
                )
            }
        }
    }
}