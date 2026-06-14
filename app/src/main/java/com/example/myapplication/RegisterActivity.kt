package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        val nicknameEditText =
            findViewById<EditText>(R.id.regNicknameEditText)

        val emailEditText =
            findViewById<EditText>(R.id.regEmailEditText)

        val passwordEditText =
            findViewById<EditText>(R.id.regPasswordEditText)

        val registerButton =
            findViewById<Button>(R.id.registerButton)

        val goLoginText =
            findViewById<TextView>(R.id.goLoginText)

        // 로그인 화면 이동
        goLoginText.setOnClickListener {
            finish()
        }

        registerButton.setOnClickListener {

            val nickname = nicknameEditText.text.toString().trim()
            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            if (nickname.isEmpty()
                || email.isEmpty()
                || password.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "모든 항목을 입력해주세요.",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            lifecycleScope.launch {

                try {

                    SupabaseClient.client.auth.signUpWith(Email) {
                        this.email = email
                        this.password = password
                    }

                    Toast.makeText(
                        this@RegisterActivity,
                        "회원가입 성공!",
                        Toast.LENGTH_LONG
                    ).show()

                    startActivity(
                        Intent(
                            this@RegisterActivity,
                            LoginActivity::class.java
                        )
                    )

                    finish()

                } catch (e: Exception) {

                    Toast.makeText(
                        this@RegisterActivity,
                        "회원가입 실패 : ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}