package com.example.loginactivity

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val username = intent.getStringExtra("USERNAME")
        val tvWelcome: TextView = findViewById(R.id.tvWelcome)

        tvWelcome.text = "Welcome, $username!"
    }
}
