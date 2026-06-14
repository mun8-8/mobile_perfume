package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import io.github.jan.supabase.auth.auth
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val emailEditText = findViewById<EditText>(R.id.emailEditText)
        val passwordEditText = findViewById<EditText>(R.id.passwordEditText)
        val loginButton = findViewById<Button>(R.id.loginButton)
        val goRegisterText = findViewById<TextView>(R.id.goRegisterText)
        val guestButton = findViewById<Button>(R.id.guestButton)

        // 회원가입 화면 이동
        goRegisterText.setOnClickListener {

            Toast.makeText(
                this,
                "클릭됨",
                Toast.LENGTH_SHORT
            ).show()

            startActivity(
                Intent(this, RegisterActivity::class.java)
            )
        }

        guestButton.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    CategoryActivity::class.java
                )
            )
        }

        // 로그인
        loginButton.setOnClickListener {

            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                    this,
                    "이메일과 비밀번호를 입력해주세요.",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {

                try {

                    SupabaseClient.client.auth.signInWith(Email) {
                        this.email = email
                        this.password = password
                    }

                    Toast.makeText(
                        this@LoginActivity,
                        "로그인 성공",
                        Toast.LENGTH_SHORT
                    ).show()

                    startActivity(
                        Intent(
                            this@LoginActivity,
                            CategoryActivity::class.java
                        )
                    )

                    finish()

                } catch (e: Exception) {

                    Toast.makeText(
                        this@LoginActivity,
                        "로그인 실패 : ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}