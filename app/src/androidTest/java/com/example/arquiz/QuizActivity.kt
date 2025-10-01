package com.example.arquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    private lateinit var optionsGroup: RadioGroup
    private lateinit var submitButton: Button
    private lateinit var question: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        question = findViewById(R.id.questionText)
        optionsGroup = findViewById(R.id.optionsGroup)
        submitButton = findViewById(R.id.submitButton)

        val objectName = intent.getStringExtra("object_name") ?: "Object"

        question.text = "What is this object?"
        findViewById<RadioButton>(R.id.optionA).text = objectName
        findViewById<RadioButton>(R.id.optionB).text = "Bottle"
        findViewById<RadioButton>(R.id.optionC).text = "Phone"

        submitButton.setOnClickListener {
            val score = "80%"
            val rewardIntent = Intent(this, RewardActivity::class.java)
            rewardIntent.putExtra("score", score)
            startActivity(rewardIntent)
        }
    }
}
