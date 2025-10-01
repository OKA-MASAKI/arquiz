package com.example.arquiz // <- replace if needed

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RewardActivity : AppCompatActivity() {

    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reward)

        resultText = findViewById(R.id.resultText)

        val score = intent.getStringExtra("score") ?: "0%"
        resultText.text = "Congrats! You scored $score"
    }
}
