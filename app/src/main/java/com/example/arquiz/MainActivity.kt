package com.example.arquiz   // change if your package is different

import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var imagePreview: ImageView
    private lateinit var scanButton: Button

    private val cameraLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val photo = result.data?.extras?.get("data") as Bitmap
            imagePreview.setImageBitmap(photo)

            val recognizedObject = recognizeObjectStub(photo)

            val quizIntent = Intent(this, QuizActivity::class.java)
            quizIntent.putExtra("object_name", recognizedObject)
            startActivity(quizIntent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imagePreview = findViewById(R.id.imagePreview)
        scanButton = findViewById(R.id.scanButton)

        scanButton.setOnClickListener {
            val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            cameraLauncher.launch(cameraIntent)
        }
    }

    private fun recognizeObjectStub(bitmap: Bitmap): String {
        return "Cup"
    }
}
